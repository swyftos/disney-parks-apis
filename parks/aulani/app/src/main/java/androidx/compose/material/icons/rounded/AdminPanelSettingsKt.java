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

/* JADX INFO: compiled from: AdminPanelSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_adminPanelSettings", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AdminPanelSettings", "Landroidx/compose/material/icons/Icons$Rounded;", "getAdminPanelSettings", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AdminPanelSettingsKt {
    private static ImageVector _adminPanelSettings;

    static {
    }

    public static final ImageVector getAdminPanelSettings(Icons.Rounded r19) {
        ImageVector r0 = _adminPanelSettings;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AdminPanelSettings", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 11.0f);
        r12.curveToRelative(0.34f, 0.0f, 0.67f, 0.04f, 1.0f, 0.09f);
        r12.verticalLineTo(7.58f);
        r12.curveToRelative(0.0f, -0.8f, -0.47f, -1.52f, -1.2f, -1.83f);
        r12.lineToRelative(-5.5f, -2.4f);
        r12.curveToRelative(-0.51f, -0.22f, -1.09f, -0.22f, -1.6f, 0.0f);
        r12.lineToRelative(-5.5f, 2.4f);
        r12.curveTo(3.47f, 6.07f, 3.0f, 6.79f, 3.0f, 7.58f);
        r12.verticalLineToRelative(3.6f);
        r12.curveToRelative(0.0f, 4.54f, 3.2f, 8.79f, 7.5f, 9.82f);
        r12.curveToRelative(0.55f, -0.13f, 1.08f, -0.32f, 1.6f, -0.55f);
        r12.curveTo(11.41f, 19.47f, 11.0f, 18.28f, 11.0f, 17.0f);
        r12.curveTo(11.0f, 13.69f, 13.69f, 11.0f, 17.0f, 11.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(17.0f, 13.0f);
        r15.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r15.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r15.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r15.curveTo(21.0f, 14.79f, 19.21f, 13.0f, 17.0f, 13.0f);
        r15.close();
        r15.moveTo(17.0f, 14.38f);
        r15.curveToRelative(0.62f, 0.0f, 1.12f, 0.51f, 1.12f, 1.12f);
        r15.reflectiveCurveToRelative(-0.51f, 1.12f, -1.12f, 1.12f);
        r15.reflectiveCurveToRelative(-1.12f, -0.51f, -1.12f, -1.12f);
        r15.reflectiveCurveTo(16.38f, 14.38f, 17.0f, 14.38f);
        r15.close();
        r15.moveTo(17.0f, 19.75f);
        r15.curveToRelative(-0.93f, 0.0f, -1.74f, -0.46f, -2.24f, -1.17f);
        r15.curveToRelative(0.05f, -0.72f, 1.51f, -1.08f, 2.24f, -1.08f);
        r15.reflectiveCurveToRelative(2.19f, 0.36f, 2.24f, 1.08f);
        r15.curveTo(18.74f, 19.29f, 17.93f, 19.75f, 17.0f, 19.75f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _adminPanelSettings = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
