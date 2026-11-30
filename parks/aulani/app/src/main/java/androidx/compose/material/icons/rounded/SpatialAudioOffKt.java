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

/* JADX INFO: compiled from: SpatialAudioOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_spatialAudioOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpatialAudioOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getSpatialAudioOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpatialAudioOffKt {
    private static ImageVector _spatialAudioOff;

    static {
    }

    public static final ImageVector getSpatialAudioOff(Icons.Rounded r20) {
        ImageVector r0 = _spatialAudioOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SpatialAudioOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r15.lineTo(2.0f, 19.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(12.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.lineToRelative(0.0f, -0.78f);
        r15.curveTo(18.0f, 17.1f, 17.39f, 16.07f, 16.39f, 15.56f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(21.11f, 1.85f);
        r18.curveToRelative(-0.37f, -0.48f, -1.08f, -0.52f, -1.5f, -0.09f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(-0.35f, 0.35f, -0.39f, 0.91f, -0.09f, 1.3f);
        r18.curveToRelative(1.17f, 1.5f, 2.64f, 5.23f, 0.0f, 8.61f);
        r18.curveToRelative(-0.3f, 0.39f, -0.26f, 0.95f, 0.09f, 1.3f);
        r18.lineToRelative(0.0f, 0.0f);
        r18.curveToRelative(0.43f, 0.43f, 1.13f, 0.38f, 1.5f, -0.09f);
        r18.curveTo(22.61f, 10.95f, 24.46f, 6.16f, 21.11f, 1.85f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(18.31f, 4.84f);
        r112.curveToRelative(-0.33f, -0.57f, -1.11f, -0.67f, -1.58f, -0.21f);
        r112.curveToRelative(-0.33f, 0.33f, -0.36f, 0.84f, -0.13f, 1.25f);
        r112.curveToRelative(0.25f, 0.44f, 0.74f, 1.69f, -0.01f, 2.99f);
        r112.curveToRelative(-0.23f, 0.4f, -0.19f, 0.9f, 0.14f, 1.22f);
        r112.lineToRelative(0.0f, 0.0f);
        r112.curveToRelative(0.47f, 0.47f, 1.25f, 0.35f, 1.58f, -0.22f);
        r112.curveTo(19.47f, 7.88f, 18.89f, 5.85f, 18.31f, 4.84f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _spatialAudioOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
