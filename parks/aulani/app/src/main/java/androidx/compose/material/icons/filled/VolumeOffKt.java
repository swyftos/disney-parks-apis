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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolumeOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_volumeOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VolumeOff", "Landroidx/compose/material/icons/Icons$Filled;", "getVolumeOff$annotations", "(Landroidx/compose/material/icons/Icons$Filled;)V", "getVolumeOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolumeOffKt {
    private static ImageVector _volumeOff;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Filled.VolumeOff", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Filled.VolumeOff", imports = {"androidx.compose.material.icons.automirrored.filled.VolumeOff"}))
    public static /* synthetic */ void getVolumeOff$annotations(Icons.Filled r0) {
    }

    public static final ImageVector getVolumeOff(Icons.Filled r19) {
        ImageVector r0 = _volumeOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.VolumeOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.5f, 12.0f);
        r12.curveToRelative(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        r12.verticalLineToRelative(2.21f);
        r12.lineToRelative(2.45f, 2.45f);
        r12.curveToRelative(0.03f, -0.2f, 0.05f, -0.41f, 0.05f, -0.63f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.94f, -0.2f, 1.82f, -0.54f, 2.64f);
        r12.lineToRelative(1.51f, 1.51f);
        r12.curveTo(20.63f, 14.91f, 21.0f, 13.5f, 21.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        r12.close();
        r12.moveTo(4.27f, 3.0f);
        r12.lineTo(3.0f, 4.27f);
        r12.lineTo(7.73f, 9.0f);
        r12.lineTo(3.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(5.0f, 5.0f);
        r12.verticalLineToRelative(-6.73f);
        r12.lineToRelative(4.25f, 4.25f);
        r12.curveToRelative(-0.67f, 0.52f, -1.42f, 0.93f, -2.25f, 1.18f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(1.38f, -0.31f, 2.63f, -0.95f, 3.69f, -1.81f);
        r12.lineTo(19.73f, 21.0f);
        r12.lineTo(21.0f, 19.73f);
        r12.lineToRelative(-9.0f, -9.0f);
        r12.lineTo(4.27f, 3.0f);
        r12.close();
        r12.moveTo(12.0f, 4.0f);
        r12.lineTo(9.91f, 6.09f);
        r12.lineTo(12.0f, 8.18f);
        r12.lineTo(12.0f, 4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volumeOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
