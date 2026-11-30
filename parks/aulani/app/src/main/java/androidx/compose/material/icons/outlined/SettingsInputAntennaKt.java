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

/* JADX INFO: compiled from: SettingsInputAntenna.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_settingsInputAntenna", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SettingsInputAntenna", "Landroidx/compose/material/icons/Icons$Outlined;", "getSettingsInputAntenna", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SettingsInputAntennaKt {
    private static ImageVector _settingsInputAntenna;

    static {
    }

    public static final ImageVector getSettingsInputAntenna(Icons.Outlined r19) {
        ImageVector r0 = _settingsInputAntenna;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SettingsInputAntenna", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 5.0f);
        r12.curveToRelative(-3.87f, 0.0f, -7.0f, 3.13f, -7.0f, 7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -2.76f, 2.24f, -5.0f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(5.0f, 2.24f, 5.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        r12.close();
        r12.moveTo(13.0f, 14.29f);
        r12.curveToRelative(0.88f, -0.39f, 1.5f, -1.26f, 1.5f, -2.29f);
        r12.curveToRelative(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        r12.reflectiveCurveTo(9.5f, 10.62f, 9.5f, 12.0f);
        r12.curveToRelative(0.0f, 1.02f, 0.62f, 1.9f, 1.5f, 2.29f);
        r12.verticalLineToRelative(3.3f);
        r12.lineTo(7.59f, 21.0f);
        r12.lineTo(9.0f, 22.41f);
        r12.lineToRelative(3.0f, -3.0f);
        r12.lineToRelative(3.0f, 3.0f);
        r12.lineTo(16.41f, 21.0f);
        r12.lineTo(13.0f, 17.59f);
        r12.verticalLineToRelative(-3.3f);
        r12.close();
        r12.moveTo(12.0f, 1.0f);
        r12.curveTo(5.93f, 1.0f, 1.0f, 5.93f, 1.0f, 12.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -4.97f, 4.03f, -9.0f, 9.0f, -9.0f);
        r12.reflectiveCurveToRelative(9.0f, 4.03f, 9.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -6.07f, -4.93f, -11.0f, -11.0f, -11.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _settingsInputAntenna = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
