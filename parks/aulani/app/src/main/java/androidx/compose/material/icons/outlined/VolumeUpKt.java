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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VolumeUp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_volumeUp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VolumeUp", "Landroidx/compose/material/icons/Icons$Outlined;", "getVolumeUp$annotations", "(Landroidx/compose/material/icons/Icons$Outlined;)V", "getVolumeUp", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VolumeUpKt {
    private static ImageVector _volumeUp;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Outlined.VolumeUp", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Outlined.VolumeUp", imports = {"androidx.compose.material.icons.automirrored.outlined.VolumeUp"}))
    public static /* synthetic */ void getVolumeUp$annotations(Icons.Outlined r0) {
    }

    public static final ImageVector getVolumeUp(Icons.Outlined r19) {
        ImageVector r0 = _volumeUp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.VolumeUp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(5.0f, 5.0f);
        r12.lineTo(12.0f, 4.0f);
        r12.lineTo(7.0f, 9.0f);
        r12.lineTo(3.0f, 9.0f);
        r12.close();
        r12.moveTo(10.0f, 8.83f);
        r12.verticalLineToRelative(6.34f);
        r12.lineTo(7.83f, 13.0f);
        r12.lineTo(5.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(2.83f);
        r12.lineTo(10.0f, 8.83f);
        r12.close();
        r12.moveTo(16.5f, 12.0f);
        r12.curveToRelative(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        r12.verticalLineToRelative(8.05f);
        r12.curveToRelative(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        r12.close();
        r12.moveTo(14.0f, 3.23f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        r12.reflectiveCurveToRelative(-2.11f, 5.85f, -5.0f, 6.71f);
        r12.verticalLineToRelative(2.06f);
        r12.curveToRelative(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        r12.curveToRelative(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _volumeUp = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
