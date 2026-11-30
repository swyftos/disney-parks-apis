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

/* JADX INFO: compiled from: ManageHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_manageHistory", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ManageHistory", "Landroidx/compose/material/icons/Icons$Rounded;", "getManageHistory", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ManageHistoryKt {
    private static ImageVector _manageHistory;

    static {
    }

    public static final ImageVector getManageHistory(Icons.Rounded r19) {
        ImageVector r0 = _manageHistory;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ManageHistory", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.75f, 19.0f);
        r12.curveToRelative(0.0f, -0.22f, -0.03f, -0.42f, -0.06f, -0.63f);
        r12.lineToRelative(0.84f, -0.73f);
        r12.curveToRelative(0.18f, -0.16f, 0.22f, -0.42f, 0.1f, -0.63f);
        r12.lineToRelative(-0.59f, -1.02f);
        r12.curveToRelative(-0.12f, -0.21f, -0.37f, -0.3f, -0.59f, -0.22f);
        r12.lineToRelative(-1.06f, 0.36f);
        r12.curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f);
        r12.lineToRelative(-0.22f, -1.09f);
        r12.curveToRelative(-0.05f, -0.23f, -0.25f, -0.4f, -0.49f, -0.4f);
        r12.horizontalLineToRelative(-1.18f);
        r12.curveToRelative(-0.24f, 0.0f, -0.44f, 0.17f, -0.49f, 0.4f);
        r12.lineToRelative(-0.22f, 1.09f);
        r12.curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f);
        r12.lineToRelative(-1.06f, -0.36f);
        r12.curveToRelative(-0.23f, -0.08f, -0.47f, 0.02f, -0.59f, 0.22f);
        r12.lineToRelative(-0.59f, 1.02f);
        r12.curveToRelative(-0.12f, 0.21f, -0.08f, 0.47f, 0.1f, 0.63f);
        r12.lineToRelative(0.84f, 0.73f);
        r12.curveToRelative(-0.03f, 0.21f, -0.06f, 0.41f, -0.06f, 0.63f);
        r12.reflectiveCurveToRelative(0.03f, 0.42f, 0.06f, 0.63f);
        r12.lineToRelative(-0.84f, 0.73f);
        r12.curveToRelative(-0.18f, 0.16f, -0.22f, 0.42f, -0.1f, 0.63f);
        r12.lineToRelative(0.59f, 1.02f);
        r12.curveToRelative(0.12f, 0.21f, 0.37f, 0.3f, 0.59f, 0.22f);
        r12.lineToRelative(1.06f, -0.36f);
        r12.curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f);
        r12.lineToRelative(0.22f, 1.09f);
        r12.curveToRelative(0.05f, 0.23f, 0.25f, 0.4f, 0.49f, 0.4f);
        r12.horizontalLineToRelative(1.18f);
        r12.curveToRelative(0.24f, 0.0f, 0.44f, -0.17f, 0.49f, -0.4f);
        r12.lineToRelative(0.22f, -1.09f);
        r12.curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f);
        r12.lineToRelative(1.06f, 0.36f);
        r12.curveToRelative(0.23f, 0.08f, 0.47f, -0.02f, 0.59f, -0.22f);
        r12.lineToRelative(0.59f, -1.02f);
        r12.curveToRelative(0.12f, -0.21f, 0.08f, -0.47f, -0.1f, -0.63f);
        r12.lineToRelative(-0.84f, -0.73f);
        r12.curveTo(22.72f, 19.42f, 22.75f, 19.22f, 22.75f, 19.0f);
        r12.close();
        r12.moveTo(19.0f, 21.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveTo(20.1f, 21.0f, 19.0f, 21.0f);
        r12.close();
        r12.moveTo(12.0f, 7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.27f, 0.11f, 0.52f, 0.29f, 0.71f);
        r12.lineToRelative(2.07f, 2.07f);
        r12.lineToRelative(1.04f, -1.79f);
        r12.lineTo(13.0f, 11.59f);
        r12.verticalLineTo(8.0f);
        r12.curveTo(13.0f, 7.45f, 12.55f, 7.0f, 12.0f, 7.0f);
        r12.close();
        r12.moveTo(4.26f, 13.0f);
        r12.curveToRelative(-0.65f, 0.0f, -1.14f, 0.61f, -0.98f, 1.24f);
        r12.curveTo(4.28f, 18.13f, 7.8f, 21.0f, 12.0f, 21.0f);
        r12.curveToRelative(0.02f, 0.0f, 0.05f, 0.0f, 0.07f, 0.0f);
        r12.lineToRelative(-1.21f, -2.09f);
        r12.curveToRelative(-2.75f, -0.45f, -4.96f, -2.51f, -5.64f, -5.18f);
        r12.curveTo(5.11f, 13.29f, 4.71f, 13.0f, 4.26f, 13.0f);
        r12.close();
        r12.moveTo(4.0f, 10.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(1.36f);
        r12.curveTo(6.65f, 4.32f, 9.17f, 3.0f, 12.0f, 3.0f);
        r12.curveToRelative(4.97f, 0.0f, 9.0f, 4.03f, 9.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -3.86f, -3.14f, -7.0f, -7.0f, -7.0f);
        r12.curveTo(9.63f, 5.0f, 7.53f, 6.19f, 6.26f, 8.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _manageHistory = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
