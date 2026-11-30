package androidx.compose.material.icons.automirrored.twotone;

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

/* JADX INFO: compiled from: VolumeOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_volumeOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VolumeOff", "Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;", "getVolumeOff", "(Landroidx/compose/material/icons/Icons$AutoMirrored$TwoTone;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolumeOffKt {
    private static ImageVector _volumeOff;

    static {
    }

    public static final ImageVector getVolumeOff(Icons.AutoMirrored.TwoTone r19) {
        ImageVector r0 = _volumeOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.TwoTone.VolumeOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.83f, 11.0f);
        r2.horizontalLineTo(5.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(2.83f);
        r2.lineTo(10.0f, 15.17f);
        r2.verticalLineToRelative(-3.76f);
        r2.lineToRelative(-1.29f, -1.29f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 0.3f, null, 0.3f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(4.34f, 2.93f);
        r14.lineTo(2.93f, 4.34f);
        r14.lineTo(7.29f, 8.7f);
        r14.lineTo(7.0f, 9.0f);
        r14.lineTo(3.0f, 9.0f);
        r14.verticalLineToRelative(6.0f);
        r14.horizontalLineToRelative(4.0f);
        r14.lineToRelative(5.0f, 5.0f);
        r14.verticalLineToRelative(-6.59f);
        r14.lineToRelative(4.18f, 4.18f);
        r14.curveToRelative(-0.65f, 0.49f, -1.38f, 0.88f, -2.18f, 1.11f);
        r14.verticalLineToRelative(2.06f);
        r14.curveToRelative(1.34f, -0.3f, 2.57f, -0.92f, 3.61f, -1.75f);
        r14.lineToRelative(2.05f, 2.05f);
        r14.lineToRelative(1.41f, -1.41f);
        r14.lineTo(4.34f, 2.93f);
        r14.close();
        r14.moveTo(10.0f, 15.17f);
        r14.lineTo(7.83f, 13.0f);
        r14.lineTo(5.0f, 13.0f);
        r14.verticalLineToRelative(-2.0f);
        r14.horizontalLineToRelative(2.83f);
        r14.lineToRelative(0.88f, -0.88f);
        r14.lineTo(10.0f, 11.41f);
        r14.verticalLineToRelative(3.76f);
        r14.close();
        r14.moveTo(19.0f, 12.0f);
        r14.curveToRelative(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
        r14.lineToRelative(1.53f, 1.53f);
        r14.curveToRelative(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
        r14.curveToRelative(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        r14.verticalLineToRelative(2.06f);
        r14.curveToRelative(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        r14.close();
        r14.moveTo(12.0f, 4.0f);
        r14.lineToRelative(-1.88f, 1.88f);
        r14.lineTo(12.0f, 7.76f);
        r14.close();
        r14.moveTo(16.5f, 12.0f);
        r14.curveToRelative(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        r14.verticalLineToRelative(1.79f);
        r14.lineToRelative(2.48f, 2.48f);
        r14.curveToRelative(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volumeOff = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
