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

/* JADX INFO: compiled from: CameraOutdoor.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cameraOutdoor", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CameraOutdoor", "Landroidx/compose/material/icons/Icons$Rounded;", "getCameraOutdoor", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CameraOutdoorKt {
    private static ImageVector _cameraOutdoor;

    static {
    }

    public static final ImageVector getCameraOutdoor(Icons.Rounded r19) {
        ImageVector r0 = _cameraOutdoor;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CameraOutdoor", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 13.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.lineToRelative(1.27f, 0.67f);
        r12.curveTo(19.6f, 16.85f, 20.0f, 16.61f, 20.0f, 16.23f);
        r12.verticalLineToRelative(-2.46f);
        r12.curveToRelative(0.0f, -0.38f, -0.4f, -0.62f, -0.73f, -0.44f);
        r12.lineTo(18.0f, 14.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        r12.moveTo(10.8f, 3.9f);
        r12.lineToRelative(-6.0f, 4.5f);
        r12.curveTo(4.3f, 8.78f, 4.0f, 9.37f, 4.0f, 10.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(13.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.lineToRelative(6.0f, -4.5f);
        r12.lineToRelative(6.0f, 4.5f);
        r12.lineToRelative(0.0f, 1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.63f, -0.3f, -1.22f, -0.8f, -1.6f);
        r12.lineToRelative(-6.0f, -4.5f);
        r12.curveTo(12.49f, 3.37f, 11.51f, 3.37f, 10.8f, 3.9f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cameraOutdoor = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
