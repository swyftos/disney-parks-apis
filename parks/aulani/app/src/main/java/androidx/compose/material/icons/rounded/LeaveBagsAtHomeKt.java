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

/* JADX INFO: compiled from: LeaveBagsAtHome.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_leaveBagsAtHome", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LeaveBagsAtHome", "Landroidx/compose/material/icons/Icons$Rounded;", "getLeaveBagsAtHome", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LeaveBagsAtHomeKt {
    private static ImageVector _leaveBagsAtHome;

    static {
    }

    public static final ImageVector getLeaveBagsAtHome(Icons.Rounded r19) {
        ImageVector r0 = _leaveBagsAtHome;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.LeaveBagsAtHome", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.86f, 9.03f);
        r12.curveTo(11.91f, 9.02f, 11.95f, 9.0f, 12.0f, 9.0f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.17f);
        r12.lineToRelative(1.75f, 1.75f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(14.5f, 9.34f, 14.84f, 9.0f, 15.25f, 9.0f);
        r12.reflectiveCurveTo(16.0f, 9.34f, 16.0f, 9.75f);
        r12.verticalLineToRelative(3.42f);
        r12.lineToRelative(3.0f, 3.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(9.45f, 2.0f, 9.0f, 2.45f, 9.0f, 3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(8.83f);
        r12.lineTo(11.86f, 9.03f);
        r12.close();
        r12.moveTo(11.0f, 4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        r12.moveTo(20.49f, 20.49f);
        r12.lineTo(3.51f, 3.51f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(2.92f, 2.92f);
        r12.curveTo(5.02f, 7.9f, 5.0f, 7.95f, 5.0f, 8.0f);
        r12.verticalLineToRelative(11.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.curveToRelative(0.34f, 0.0f, 0.65f, -0.09f, 0.93f, -0.24f);
        r12.lineToRelative(1.14f, 1.14f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.curveTo(20.88f, 21.51f, 20.88f, 20.88f, 20.49f, 20.49f);
        r12.close();
        r12.moveTo(8.75f, 18.0f);
        r12.curveTo(8.34f, 18.0f, 8.0f, 17.66f, 8.0f, 17.25f);
        r12.verticalLineToRelative(-6.42f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.verticalLineToRelative(4.92f);
        r12.curveTo(9.5f, 17.66f, 9.16f, 18.0f, 8.75f, 18.0f);
        r12.close();
        r12.moveTo(12.0f, 18.0f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineToRelative(-3.17f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.verticalLineToRelative(1.67f);
        r12.curveTo(12.75f, 17.66f, 12.41f, 18.0f, 12.0f, 18.0f);
        r12.close();
        r12.moveTo(14.52f, 17.35f);
        r12.lineToRelative(0.63f, 0.63f);
        r12.curveTo(14.82f, 17.93f, 14.57f, 17.68f, 14.52f, 17.35f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _leaveBagsAtHome = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
