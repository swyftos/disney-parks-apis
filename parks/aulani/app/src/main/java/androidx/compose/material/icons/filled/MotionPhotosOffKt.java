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

/* JADX INFO: compiled from: MotionPhotosOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motionPhotosOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MotionPhotosOff", "Landroidx/compose/material/icons/Icons$Filled;", "getMotionPhotosOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotionPhotosOffKt {
    private static ImageVector _motionPhotosOff;

    static {
    }

    public static final ImageVector getMotionPhotosOff(Icons.Filled r19) {
        ImageVector r0 = _motionPhotosOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.MotionPhotosOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.84f, 20.84f);
        r12.lineTo(3.16f, 3.16f);
        r12.lineTo(1.89f, 4.43f);
        r12.lineToRelative(1.89f, 1.89f);
        r12.curveTo(2.66f, 7.93f, 2.0f, 9.89f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r12.curveToRelative(2.11f, 0.0f, 4.07f, -0.66f, 5.68f, -1.77f);
        r12.lineToRelative(1.89f, 1.89f);
        r12.lineToRelative(1.27f, -1.28f);
        r12.close();
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r12.curveToRelative(0.0f, -1.55f, 0.45f, -3.0f, 1.22f, -4.23f);
        r12.lineToRelative(1.46f, 1.46f);
        r12.curveTo(6.25f, 10.06f, 6.0f, 11.0f, 6.0f, 12.0f);
        r12.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r12.curveToRelative(1.0f, 0.0f, 1.94f, -0.25f, 2.77f, -0.68f);
        r12.lineToRelative(1.46f, 1.46f);
        r12.curveTo(15.0f, 19.55f, 13.55f, 20.0f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(6.32f, 3.77f);
        r12.curveTo(7.93f, 2.66f, 9.89f, 2.0f, 12.0f, 2.0f);
        r12.curveToRelative(5.52f, 0.0f, 10.0f, 4.48f, 10.0f, 10.0f);
        r12.curveToRelative(0.0f, 2.11f, -0.66f, 4.07f, -1.77f, 5.68f);
        r12.lineToRelative(-1.45f, -1.45f);
        r12.curveTo(19.55f, 15.0f, 20.0f, 13.55f, 20.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.41f, -3.59f, -8.0f, -8.0f, -8.0f);
        r12.curveToRelative(-1.55f, 0.0f, -3.0f, 0.45f, -4.23f, 1.22f);
        r12.lineTo(6.32f, 3.77f);
        r12.close();
        r12.moveTo(18.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.0f, -0.25f, 1.94f, -0.68f, 2.77f);
        r12.lineTo(9.23f, 6.68f);
        r12.curveTo(10.06f, 6.25f, 11.0f, 6.0f, 12.0f, 6.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motionPhotosOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
