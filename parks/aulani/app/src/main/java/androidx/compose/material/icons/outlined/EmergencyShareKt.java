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

/* JADX INFO: compiled from: EmergencyShare.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emergencyShare", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmergencyShare", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmergencyShare", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmergencyShareKt {
    private static ImageVector _emergencyShare;

    static {
    }

    public static final ImageVector getEmergencyShare(Icons.Outlined r19) {
        ImageVector r0 = _emergencyShare;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EmergencyShare", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.68f, 0.78f, 4.95f, 2.05f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.curveTo(14.63f, 6.56f, 13.38f, 6.0f, 12.0f, 6.0f);
        r12.reflectiveCurveTo(9.37f, 6.56f, 8.46f, 7.46f);
        r12.lineTo(7.05f, 6.05f);
        r12.curveTo(8.32f, 4.78f, 10.07f, 4.0f, 12.0f, 4.0f);
        r12.close();
        r12.moveTo(19.78f, 3.23f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.curveTo(16.74f, 3.01f, 14.49f, 2.0f, 12.01f, 2.0f);
        r12.reflectiveCurveTo(7.27f, 3.01f, 5.64f, 4.63f);
        r12.lineTo(4.22f, 3.22f);
        r12.curveTo(6.22f, 1.23f, 8.97f, 0.0f, 12.01f, 0.0f);
        r12.reflectiveCurveTo(17.79f, 1.23f, 19.78f, 3.23f);
        r12.close();
        r12.moveTo(12.0f, 11.0f);
        r12.curveToRelative(1.94f, 0.0f, 4.0f, 1.45f, 4.0f, 4.15f);
        r12.curveToRelative(0.0f, 0.94f, -0.55f, 2.93f, -4.0f, 6.17f);
        r12.curveToRelative(-3.45f, -3.24f, -4.0f, -5.23f, -4.0f, -6.17f);
        r12.curveTo(8.0f, 12.45f, 10.06f, 11.0f, 12.0f, 11.0f);
        r12.close();
        r12.moveTo(12.0f, 9.0f);
        r12.curveToRelative(-3.15f, 0.0f, -6.0f, 2.41f, -6.0f, 6.15f);
        r12.curveToRelative(0.0f, 2.49f, 2.0f, 5.44f, 6.0f, 8.85f);
        r12.curveToRelative(4.0f, -3.41f, 6.0f, -6.36f, 6.0f, -8.85f);
        r12.curveTo(18.0f, 11.41f, 15.15f, 9.0f, 12.0f, 9.0f);
        r12.close();
        r12.moveTo(13.5f, 15.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        r12.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.curveTo(12.83f, 16.5f, 13.5f, 15.83f, 13.5f, 15.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emergencyShare = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
