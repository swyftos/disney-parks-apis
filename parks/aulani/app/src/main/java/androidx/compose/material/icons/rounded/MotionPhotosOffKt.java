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

/* JADX INFO: compiled from: MotionPhotosOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motionPhotosOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MotionPhotosOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getMotionPhotosOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotionPhotosOffKt {
    private static ImageVector _motionPhotosOff;

    static {
    }

    public static final ImageVector getMotionPhotosOff(Icons.Rounded r19) {
        ImageVector r0 = _motionPhotosOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MotionPhotosOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(-0.92f, 0.0f, -1.8f, 0.22f, -2.58f, 0.59f);
        r12.lineToRelative(7.99f, 7.99f);
        r12.curveTo(17.78f, 13.8f, 18.0f, 12.92f, 18.0f, 12.0f);
        r12.curveTo(18.0f, 8.69f, 15.31f, 6.0f, 12.0f, 6.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(2.1f, 3.51f);
        r15.lineTo(2.1f, 3.51f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        r15.lineToRelative(1.56f, 1.56f);
        r15.curveToRelative(-1.25f, 1.88f, -1.88f, 4.21f, -1.59f, 6.7f);
        r15.curveToRelative(0.52f, 4.54f, 4.21f, 8.23f, 8.75f, 8.75f);
        r15.curveToRelative(2.49f, 0.28f, 4.81f, -0.34f, 6.69f, -1.59f);
        r15.lineToRelative(1.56f, 1.56f);
        r15.curveToRelative(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        r15.lineToRelative(0.0f, 0.0f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineTo(3.51f, 3.51f);
        r15.curveTo(3.13f, 3.13f, 2.49f, 3.12f, 2.1f, 3.51f);
        r15.close();
        r15.moveTo(12.0f, 20.0f);
        r15.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r15.curveToRelative(0.0f, -1.48f, 0.41f, -2.86f, 1.12f, -4.06f);
        r15.lineToRelative(1.47f, 1.47f);
        r15.curveTo(6.22f, 10.2f, 6.0f, 11.08f, 6.0f, 12.0f);
        r15.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r15.curveToRelative(0.92f, 0.0f, 1.8f, -0.22f, 2.58f, -0.59f);
        r15.lineToRelative(1.47f, 1.47f);
        r15.curveTo(14.86f, 19.59f, 13.48f, 20.0f, 12.0f, 20.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(12.0f, 4.0f);
        r18.curveToRelative(4.41f, 0.0f, 8.0f, 3.59f, 8.0f, 8.0f);
        r18.curveToRelative(0.0f, 1.48f, -0.41f, 2.86f, -1.12f, 4.05f);
        r18.lineToRelative(1.45f, 1.45f);
        r18.curveTo(21.39f, 15.93f, 22.0f, 14.04f, 22.0f, 12.0f);
        r18.curveToRelative(0.0f, -5.52f, -4.48f, -10.0f, -10.0f, -10.0f);
        r18.curveTo(9.96f, 2.0f, 8.07f, 2.61f, 6.49f, 3.66f);
        r18.lineToRelative(1.45f, 1.45f);
        r18.curveTo(9.14f, 4.41f, 10.52f, 4.0f, 12.0f, 4.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motionPhotosOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
