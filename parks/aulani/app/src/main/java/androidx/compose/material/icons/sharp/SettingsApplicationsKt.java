package androidx.compose.material.icons.sharp;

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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_settingsApplications", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SettingsApplications", "Landroidx/compose/material/icons/Icons$Sharp;", "getSettingsApplications", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SettingsApplicationsKt {
    private static ImageVector _settingsApplications;

    static {
    }

    public static final ImageVector getSettingsApplications(Icons.Sharp r20) {
        ImageVector r0 = _settingsApplications;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.SettingsApplications", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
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
        r12.moveTo(17.25f, 12.0f);
        r12.curveToRelative(0.0f, 0.24f, -0.02f, 0.47f, -0.05f, 0.71f);
        r12.lineToRelative(0.01f, -0.02f);
        r12.lineToRelative(1.47f, 1.16f);
        r12.curveToRelative(0.14f, 0.1f, 0.23f, 0.18f, 0.23f, 0.18f);
        r12.lineToRelative(-1.7f, 2.94f);
        r12.lineToRelative(-2.02f, -0.8f);
        r12.lineToRelative(0.02f, -0.03f);
        r12.curveToRelative(-0.37f, 0.29f, -0.77f, 0.53f, -1.21f, 0.71f);
        r12.horizontalLineToRelative(0.01f);
        r12.lineToRelative(-0.27f, 1.85f);
        r12.curveToRelative(-0.02f, 0.17f, -0.04f, 0.3f, -0.04f, 0.3f);
        r12.horizontalLineToRelative(-3.4f);
        r12.lineToRelative(-0.31f, -2.15f);
        r12.lineTo(10.0f, 16.85f);
        r12.curveToRelative(-0.44f, -0.18f, -0.84f, -0.42f, -1.21f, -0.71f);
        r12.lineToRelative(0.02f, 0.03f);
        r12.lineToRelative(-2.02f, 0.8f);
        r12.lineToRelative(-1.7f, -2.94f);
        r12.reflectiveCurveToRelative(0.1f, -0.08f, 0.23f, -0.18f);
        r12.lineToRelative(1.47f, -1.16f);
        r12.lineToRelative(0.01f, 0.02f);
        r12.curveToRelative(-0.03f, -0.24f, -0.05f, -0.47f, -0.05f, -0.71f);
        r12.reflectiveCurveToRelative(0.02f, -0.47f, 0.05f, -0.69f);
        r12.lineToRelative(-0.01f, 0.01f);
        r12.lineToRelative(-1.7f, -1.34f);
        r12.lineToRelative(1.7f, -2.95f);
        r12.lineToRelative(2.01f, 0.81f);
        r12.verticalLineToRelative(0.01f);
        r12.curveToRelative(0.37f, -0.28f, 0.77f, -0.52f, 1.2f, -0.7f);
        r12.horizontalLineToRelative(-0.01f);
        r12.lineTo(10.3f, 5.0f);
        r12.horizontalLineToRelative(3.41f);
        r12.lineToRelative(0.3f, 2.15f);
        r12.lineTo(14.0f, 7.15f);
        r12.curveToRelative(0.43f, 0.18f, 0.83f, 0.42f, 1.2f, 0.7f);
        r12.verticalLineToRelative(-0.01f);
        r12.lineToRelative(2.01f, -0.81f);
        r12.lineToRelative(1.7f, 2.95f);
        r12.lineToRelative(-1.71f, 1.34f);
        r12.lineToRelative(-0.01f, -0.01f);
        r12.curveToRelative(0.04f, 0.22f, 0.06f, 0.45f, 0.06f, 0.69f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 12.0f);
        r15.moveToRelative(-2.45f, 0.0f);
        r15.arcToRelative(2.45f, 2.45f, 0.0f, true, true, 4.9f, 0.0f);
        r15.arcToRelative(2.45f, 2.45f, 0.0f, true, true, -4.9f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _settingsApplications = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
