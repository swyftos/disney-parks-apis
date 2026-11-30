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

/* JADX INFO: compiled from: SettingsVoice.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_settingsVoice", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SettingsVoice", "Landroidx/compose/material/icons/Icons$Rounded;", "getSettingsVoice", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SettingsVoiceKt {
    private static ImageVector _settingsVoice;

    static {
    }

    public static final ImageVector getSettingsVoice(Icons.Rounded r19) {
        ImageVector r0 = _settingsVoice;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SettingsVoice", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.0f, 24.0f);
        r12.lineTo(8.0f, 24.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(7.0f, 23.55f, 7.45f, 24.0f, 8.0f, 24.0f);
        r12.close();
        r12.moveTo(12.0f, 24.0f);
        r12.lineTo(12.0f, 24.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(11.0f, 23.55f, 11.45f, 24.0f, 12.0f, 24.0f);
        r12.close();
        r12.moveTo(16.0f, 24.0f);
        r12.lineTo(16.0f, 24.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(15.0f, 23.55f, 15.45f, 24.0f, 16.0f, 24.0f);
        r12.close();
        r12.moveTo(9.0f, 10.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        r12.reflectiveCurveTo(9.0f, 11.66f, 9.0f, 10.0f);
        r12.close();
        r12.moveTo(17.91f, 10.0f);
        r12.curveToRelative(0.61f, 0.0f, 1.09f, 0.54f, 1.0f, 1.14f);
        r12.curveToRelative(-0.49f, 3.0f, -2.89f, 5.34f, -5.91f, 5.78f);
        r12.verticalLineTo(19.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-2.08f);
        r12.curveToRelative(-3.02f, -0.44f, -5.42f, -2.78f, -5.91f, -5.78f);
        r12.curveToRelative(-0.1f, -0.6f, 0.39f, -1.14f, 1.0f, -1.14f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.49f, 0.0f, 0.9f, 0.36f, 0.98f, 0.85f);
        r12.curveTo(7.48f, 13.21f, 9.53f, 15.0f, 12.0f, 15.0f);
        r12.reflectiveCurveToRelative(4.52f, -1.79f, 4.93f, -4.15f);
        r12.curveTo(17.01f, 10.36f, 17.42f, 10.0f, 17.91f, 10.0f);
        r12.lineTo(17.91f, 10.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _settingsVoice = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
