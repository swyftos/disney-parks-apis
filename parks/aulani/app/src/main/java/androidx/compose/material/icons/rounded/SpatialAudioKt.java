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

/* JADX INFO: compiled from: SpatialAudio.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_spatialAudio", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SpatialAudio", "Landroidx/compose/material/icons/Icons$Rounded;", "getSpatialAudio", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpatialAudioKt {
    private static ImageVector _spatialAudio;

    static {
    }

    public static final ImageVector getSpatialAudio(Icons.Rounded r20) {
        ImageVector r0 = _spatialAudio;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SpatialAudio", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.11f, 7.95f);
        r12.curveToRelative(-1.89f, -0.23f, -5.57f, -1.83f, -6.09f, -6.09f);
        r12.curveTo(15.96f, 1.36f, 15.54f, 1.0f, 15.04f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.6f, 0.0f, -1.07f, 0.53f, -1.0f, 1.13f);
        r12.curveToRelative(0.31f, 2.43f, 2.38f, 7.12f, 7.8f, 7.8f);
        r12.curveToRelative(0.6f, 0.08f, 1.13f, -0.4f, 1.13f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(22.97f, 8.43f, 22.6f, 8.01f, 22.11f, 7.95f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(21.71f, 5.83f);
        r15.curveToRelative(0.64f, 0.17f, 1.26f, -0.31f, 1.26f, -0.97f);
        r15.curveToRelative(0.0f, -0.47f, -0.34f, -0.85f, -0.79f, -0.97f);
        r15.curveToRelative(-0.49f, -0.14f, -1.72f, -0.68f, -2.11f, -2.13f);
        r15.curveTo(19.95f, 1.32f, 19.57f, 1.0f, 19.11f, 1.0f);
        r15.horizontalLineTo(19.1f);
        r15.curveToRelative(-0.66f, 0.0f, -1.14f, 0.64f, -0.96f, 1.28f);
        r15.curveTo(18.74f, 4.5f, 20.58f, 5.53f, 21.71f, 5.83f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(10.0f, 9.0f);
        r18.moveToRelative(-4.0f, 0.0f);
        r18.arcToRelative(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f);
        r18.arcToRelative(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(16.39f, 15.56f);
        r112.curveTo(14.71f, 14.7f, 12.53f, 14.0f, 10.0f, 14.0f);
        r112.curveToRelative(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        r112.curveTo(2.61f, 16.07f, 2.0f, 17.1f, 2.0f, 18.22f);
        r112.verticalLineTo(21.0f);
        r112.horizontalLineToRelative(16.0f);
        r112.verticalLineToRelative(-2.78f);
        r112.curveTo(18.0f, 17.1f, 17.39f, 16.07f, 16.39f, 15.56f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _spatialAudio = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
