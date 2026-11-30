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

/* JADX INFO: compiled from: ManageHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_manageHistory", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ManageHistory", "Landroidx/compose/material/icons/Icons$Outlined;", "getManageHistory", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ManageHistoryKt {
    private static ImageVector _manageHistory;

    static {
    }

    public static final ImageVector getManageHistory(Icons.Outlined r19) {
        ImageVector r0 = _manageHistory;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ManageHistory", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.69f, 18.37f);
        r12.lineToRelative(1.14f, -1.0f);
        r12.lineToRelative(-1.0f, -1.73f);
        r12.lineToRelative(-1.45f, 0.49f);
        r12.curveToRelative(-0.32f, -0.27f, -0.68f, -0.48f, -1.08f, -0.63f);
        r12.lineTo(20.0f, 14.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineToRelative(-0.3f, 1.49f);
        r12.curveToRelative(-0.4f, 0.15f, -0.76f, 0.36f, -1.08f, 0.63f);
        r12.lineToRelative(-1.45f, -0.49f);
        r12.lineToRelative(-1.0f, 1.73f);
        r12.lineToRelative(1.14f, 1.0f);
        r12.curveToRelative(-0.08f, 0.5f, -0.08f, 0.76f, 0.0f, 1.26f);
        r12.lineToRelative(-1.14f, 1.0f);
        r12.lineToRelative(1.0f, 1.73f);
        r12.lineToRelative(1.45f, -0.49f);
        r12.curveToRelative(0.32f, 0.27f, 0.68f, 0.48f, 1.08f, 0.63f);
        r12.lineTo(18.0f, 24.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(0.3f, -1.49f);
        r12.curveToRelative(0.4f, -0.15f, 0.76f, -0.36f, 1.08f, -0.63f);
        r12.lineToRelative(1.45f, 0.49f);
        r12.lineToRelative(1.0f, -1.73f);
        r12.lineToRelative(-1.14f, -1.0f);
        r12.curveTo(22.77f, 19.13f, 22.77f, 18.87f, 22.69f, 18.37f);
        r12.close();
        r12.moveTo(19.0f, 21.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveTo(20.1f, 21.0f, 19.0f, 21.0f);
        r12.close();
        r12.moveTo(11.0f, 7.0f);
        r12.verticalLineToRelative(5.41f);
        r12.lineToRelative(2.36f, 2.36f);
        r12.lineToRelative(1.04f, -1.79f);
        r12.lineTo(13.0f, 11.59f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(11.0f);
        r12.close();
        r12.moveTo(21.0f, 12.0f);
        r12.curveToRelative(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        r12.curveTo(9.17f, 3.0f, 6.65f, 4.32f, 5.0f, 6.36f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineTo(8.0f);
        r12.horizontalLineTo(6.26f);
        r12.curveTo(7.53f, 6.19f, 9.63f, 5.0f, 12.0f, 5.0f);
        r12.curveToRelative(3.86f, 0.0f, 7.0f, 3.14f, 7.0f, 7.0f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(10.86f, 18.91f);
        r12.curveTo(7.87f, 18.42f, 5.51f, 16.01f, 5.08f, 13.0f);
        r12.horizontalLineTo(3.06f);
        r12.curveToRelative(0.5f, 4.5f, 4.31f, 8.0f, 8.94f, 8.0f);
        r12.curveToRelative(0.02f, 0.0f, 0.05f, 0.0f, 0.07f, 0.0f);
        r12.lineTo(10.86f, 18.91f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _manageHistory = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
