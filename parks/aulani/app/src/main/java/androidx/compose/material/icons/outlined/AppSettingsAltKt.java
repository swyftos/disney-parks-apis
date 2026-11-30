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

/* JADX INFO: compiled from: AppSettingsAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_appSettingsAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AppSettingsAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getAppSettingsAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AppSettingsAltKt {
    private static ImageVector _appSettingsAlt;

    static {
    }

    public static final ImageVector getAppSettingsAlt(Icons.Outlined r19) {
        ImageVector r0 = _appSettingsAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AppSettingsAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.81f, 12.74f);
        r12.lineToRelative(-0.82f, -0.63f);
        r12.curveToRelative(0.0f, -0.09f, 0.0f, -0.13f, 0.0f, -0.22f);
        r12.lineToRelative(0.8f, -0.63f);
        r12.curveToRelative(0.16f, -0.12f, 0.2f, -0.34f, 0.1f, -0.51f);
        r12.lineToRelative(-0.85f, -1.48f);
        r12.curveToRelative(-0.07f, -0.13f, -0.21f, -0.2f, -0.35f, -0.2f);
        r12.curveToRelative(-0.05f, 0.0f, -0.1f, 0.01f, -0.15f, 0.03f);
        r12.lineToRelative(-0.95f, 0.38f);
        r12.curveToRelative(-0.08f, -0.05f, -0.11f, -0.07f, -0.19f, -0.11f);
        r12.lineToRelative(-0.15f, -1.01f);
        r12.curveTo(19.22f, 8.15f, 19.05f, 8.0f, 18.85f, 8.0f);
        r12.horizontalLineToRelative(-1.71f);
        r12.curveToRelative(-0.2f, 0.0f, -0.37f, 0.15f, -0.4f, 0.34f);
        r12.lineTo(16.6f, 9.35f);
        r12.curveToRelative(-0.03f, 0.02f, -0.07f, 0.03f, -0.1f, 0.05f);
        r12.curveToRelative(-0.03f, 0.02f, -0.06f, 0.04f, -0.09f, 0.06f);
        r12.lineToRelative(-0.95f, -0.38f);
        r12.curveToRelative(-0.05f, -0.02f, -0.1f, -0.03f, -0.15f, -0.03f);
        r12.curveToRelative(-0.14f, 0.0f, -0.27f, 0.07f, -0.35f, 0.2f);
        r12.lineToRelative(-0.85f, 1.48f);
        r12.curveToRelative(-0.1f, 0.17f, -0.06f, 0.39f, 0.1f, 0.51f);
        r12.lineToRelative(0.8f, 0.63f);
        r12.curveToRelative(0.0f, 0.09f, 0.0f, 0.13f, 0.0f, 0.23f);
        r12.lineToRelative(-0.8f, 0.63f);
        r12.curveToRelative(-0.16f, 0.12f, -0.2f, 0.34f, -0.1f, 0.51f);
        r12.lineToRelative(0.85f, 1.48f);
        r12.curveToRelative(0.07f, 0.13f, 0.21f, 0.2f, 0.35f, 0.2f);
        r12.curveToRelative(0.05f, 0.0f, 0.1f, -0.01f, 0.15f, -0.03f);
        r12.lineToRelative(0.95f, -0.37f);
        r12.curveToRelative(0.08f, 0.05f, 0.12f, 0.07f, 0.2f, 0.11f);
        r12.lineToRelative(0.15f, 1.01f);
        r12.curveToRelative(0.03f, 0.2f, 0.2f, 0.34f, 0.4f, 0.34f);
        r12.horizontalLineToRelative(1.71f);
        r12.curveToRelative(0.2f, 0.0f, 0.37f, -0.15f, 0.4f, -0.34f);
        r12.lineToRelative(0.15f, -1.01f);
        r12.curveToRelative(0.03f, -0.02f, 0.07f, -0.03f, 0.1f, -0.05f);
        r12.curveToRelative(0.03f, -0.02f, 0.06f, -0.04f, 0.09f, -0.06f);
        r12.lineToRelative(0.95f, 0.38f);
        r12.curveToRelative(0.05f, 0.02f, 0.1f, 0.03f, 0.15f, 0.03f);
        r12.curveToRelative(0.14f, 0.0f, 0.27f, -0.07f, 0.35f, -0.2f);
        r12.lineToRelative(0.85f, -1.48f);
        r12.curveTo(22.01f, 13.08f, 21.97f, 12.86f, 21.81f, 12.74f);
        r12.close();
        r12.moveTo(18.0f, 13.5f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.curveTo(19.5f, 12.83f, 18.83f, 13.5f, 18.0f, 13.5f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveTo(5.9f, 1.0f, 5.0f, 1.9f, 5.0f, 3.0f);
        r12.verticalLineToRelative(18.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(7.0f, 3.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(3.0f);
        r12.close();
        r12.moveTo(17.0f, 21.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _appSettingsAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
