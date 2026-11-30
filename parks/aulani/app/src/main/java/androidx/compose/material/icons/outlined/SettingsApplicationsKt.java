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

/* JADX INFO: compiled from: SettingsApplications.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_settingsApplications", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SettingsApplications", "Landroidx/compose/material/icons/Icons$Outlined;", "getSettingsApplications", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SettingsApplicationsKt {
    private static ImageVector _settingsApplications;

    static {
    }

    public static final ImageVector getSettingsApplications(Icons.Outlined r19) {
        ImageVector r0 = _settingsApplications;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SettingsApplications", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.21f, 13.97f);
        r12.lineToRelative(1.2f, 2.07f);
        r12.curveToRelative(0.08f, 0.13f, 0.23f, 0.18f, 0.37f, 0.13f);
        r12.lineToRelative(1.49f, -0.6f);
        r12.curveToRelative(0.31f, 0.24f, 0.64f, 0.44f, 1.01f, 0.59f);
        r12.lineToRelative(0.22f, 1.59f);
        r12.curveToRelative(0.03f, 0.14f, 0.15f, 0.25f, 0.3f, 0.25f);
        r12.horizontalLineToRelative(2.4f);
        r12.curveToRelative(0.15f, 0.0f, 0.27f, -0.11f, 0.3f, -0.26f);
        r12.lineToRelative(0.22f, -1.59f);
        r12.curveToRelative(0.36f, -0.15f, 0.7f, -0.35f, 1.01f, -0.59f);
        r12.lineToRelative(1.49f, 0.6f);
        r12.curveToRelative(0.14f, 0.05f, 0.29f, 0.0f, 0.37f, -0.13f);
        r12.lineToRelative(1.2f, -2.07f);
        r12.curveToRelative(0.08f, -0.13f, 0.04f, -0.29f, -0.07f, -0.39f);
        r12.lineToRelative(-1.27f, -0.99f);
        r12.curveToRelative(0.03f, -0.19f, 0.04f, -0.39f, 0.04f, -0.58f);
        r12.curveToRelative(0.0f, -0.2f, -0.02f, -0.39f, -0.04f, -0.59f);
        r12.lineToRelative(1.27f, -0.99f);
        r12.curveToRelative(0.11f, -0.09f, 0.15f, -0.26f, 0.07f, -0.39f);
        r12.lineToRelative(-1.2f, -2.07f);
        r12.curveToRelative(-0.08f, -0.13f, -0.23f, -0.18f, -0.37f, -0.13f);
        r12.lineToRelative(-1.49f, 0.6f);
        r12.curveToRelative(-0.31f, -0.24f, -0.64f, -0.44f, -1.01f, -0.59f);
        r12.lineToRelative(-0.22f, -1.59f);
        r12.curveToRelative(-0.03f, -0.14f, -0.15f, -0.25f, -0.3f, -0.25f);
        r12.horizontalLineToRelative(-2.4f);
        r12.curveToRelative(-0.15f, 0.0f, -0.27f, 0.11f, -0.3f, 0.26f);
        r12.lineToRelative(-0.22f, 1.59f);
        r12.curveToRelative(-0.36f, 0.15f, -0.71f, 0.34f, -1.01f, 0.58f);
        r12.lineToRelative(-1.49f, -0.6f);
        r12.curveToRelative(-0.14f, -0.05f, -0.29f, 0.0f, -0.37f, 0.13f);
        r12.lineToRelative(-1.2f, 2.07f);
        r12.curveToRelative(-0.08f, 0.13f, -0.04f, 0.29f, 0.07f, 0.39f);
        r12.lineToRelative(1.27f, 0.99f);
        r12.curveToRelative(-0.03f, 0.2f, -0.05f, 0.39f, -0.05f, 0.59f);
        r12.curveToRelative(0.0f, 0.2f, 0.02f, 0.39f, 0.04f, 0.59f);
        r12.lineToRelative(-1.27f, 0.99f);
        r12.curveToRelative(-0.11f, 0.1f, -0.14f, 0.26f, -0.06f, 0.39f);
        r12.close();
        r12.moveTo(12.0f, 10.29f);
        r12.curveToRelative(0.94f, 0.0f, 1.71f, 0.77f, 1.71f, 1.71f);
        r12.reflectiveCurveToRelative(-0.77f, 1.71f, -1.71f, 1.71f);
        r12.reflectiveCurveToRelative(-1.71f, -0.77f, -1.71f, -1.71f);
        r12.reflectiveCurveToRelative(0.77f, -1.71f, 1.71f, -1.71f);
        r12.close();
        r12.moveTo(19.0f, 3.0f);
        r12.lineTo(5.0f, 3.0f);
        r12.curveToRelative(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.11f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.lineTo(21.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.89f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(19.0f, 19.0f);
        r12.lineTo(5.0f, 19.0f);
        r12.lineTo(5.0f, 5.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineToRelative(14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _settingsApplications = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
