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

/* JADX INFO: compiled from: SurroundSound.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_surroundSound", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SurroundSound", "Landroidx/compose/material/icons/Icons$Outlined;", "getSurroundSound", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SurroundSoundKt {
    private static ImageVector _surroundSound;

    static {
    }

    public static final ImageVector getSurroundSound(Icons.Outlined r19) {
        ImageVector r0 = _surroundSound;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SurroundSound", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 4.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.curveTo(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        r12.close();
        r12.moveTo(20.0f, 18.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(8.29f, 15.71f);
        r15.curveTo(7.27f, 14.69f, 6.75f, 13.35f, 6.75f, 12.0f);
        r15.curveToRelative(0.0f, -1.35f, 0.52f, -2.69f, 1.53f, -3.72f);
        r15.lineTo(7.05f, 7.05f);
        r15.curveTo(5.68f, 8.41f, 5.0f, 10.21f, 5.0f, 12.0f);
        r15.reflectiveCurveToRelative(0.68f, 3.59f, 2.06f, 4.94f);
        r15.lineTo(8.29f, 15.71f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.0f, 15.5f);
        r18.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r18.curveToRelative(0.0f, -1.93f, -1.57f, -3.5f, -3.5f, -3.5f);
        r18.curveToRelative(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        r18.curveTo(8.5f, 13.93f, 10.07f, 15.5f, 12.0f, 15.5f);
        r18.close();
        r18.moveTo(12.0f, 10.5f);
        r18.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r18.reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f);
        r18.reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f);
        r18.reflectiveCurveTo(11.17f, 10.5f, 12.0f, 10.5f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(15.72f, 15.72f);
        r112.lineToRelative(1.23f, 1.23f);
        r112.curveTo(18.32f, 15.59f, 19.0f, 13.79f, 19.0f, 12.0f);
        r112.reflectiveCurveToRelative(-0.68f, -3.59f, -2.06f, -4.94f);
        r112.lineToRelative(-1.23f, 1.23f);
        r112.curveToRelative(1.02f, 1.02f, 1.54f, 2.36f, 1.54f, 3.71f);
        r112.curveTo(17.25f, 13.35f, 16.73f, 14.69f, 15.72f, 15.72f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _surroundSound = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
