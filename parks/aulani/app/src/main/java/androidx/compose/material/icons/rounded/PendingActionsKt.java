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

/* JADX INFO: compiled from: PendingActions.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_pendingActions", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PendingActions", "Landroidx/compose/material/icons/Icons$Rounded;", "getPendingActions", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PendingActionsKt {
    private static ImageVector _pendingActions;

    static {
    }

    public static final ImageVector getPendingActions(Icons.Rounded r19) {
        ImageVector r0 = _pendingActions;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PendingActions", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 3.0f);
        r12.horizontalLineToRelative(-3.18f);
        r12.curveTo(14.4f, 1.84f, 13.3f, 1.0f, 12.0f, 1.0f);
        r12.reflectiveCurveTo(9.6f, 1.84f, 9.18f, 3.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveTo(4.9f, 3.0f, 4.0f, 3.9f, 4.0f, 5.0f);
        r12.verticalLineToRelative(15.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(6.11f);
        r12.curveToRelative(-0.59f, -0.57f, -1.07f, -1.25f, -1.42f, -2.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(5.08f);
        r12.curveToRelative(0.71f, 0.1f, 1.38f, 0.31f, 2.0f, 0.6f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(20.0f, 3.9f, 19.1f, 3.0f, 18.0f, 3.0f);
        r12.close();
        r12.moveTo(12.0f, 5.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveTo(13.0f, 4.55f, 12.55f, 5.0f, 12.0f, 5.0f);
        r12.close();
        r12.moveTo(17.0f, 12.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r12.curveToRelative(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        r12.reflectiveCurveTo(19.76f, 12.0f, 17.0f, 12.0f);
        r12.close();
        r12.moveTo(18.29f, 19.0f);
        r12.lineToRelative(-1.65f, -1.65f);
        r12.curveToRelative(-0.09f, -0.09f, -0.15f, -0.22f, -0.15f, -0.35f);
        r12.lineToRelative(0.0f, -2.49f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.lineToRelative(0.0f, 2.29f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveToRelative(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(18.8f, 19.2f, 18.49f, 19.2f, 18.29f, 19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _pendingActions = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
