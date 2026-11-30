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

/* JADX INFO: compiled from: EditNotifications.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_editNotifications", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EditNotifications", "Landroidx/compose/material/icons/Icons$Rounded;", "getEditNotifications", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditNotificationsKt {
    private static ImageVector _editNotifications;

    static {
    }

    public static final ImageVector getEditNotifications(Icons.Rounded r19) {
        ImageVector r0 = _editNotifications;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.EditNotifications", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.58f, 6.25f);
        r12.lineToRelative(1.77f, 1.77f);
        r12.lineToRelative(-4.84f, 4.84f);
        r12.curveTo(14.42f, 12.95f, 14.29f, 13.0f, 14.16f, 13.0f);
        r12.horizontalLineTo(13.1f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-1.06f);
        r12.curveToRelative(0.0f, -0.13f, 0.05f, -0.26f, 0.15f, -0.35f);
        r12.lineTo(17.58f, 6.25f);
        r12.close();
        r12.moveTo(20.85f, 5.81f);
        r12.lineToRelative(-1.06f, -1.06f);
        r12.curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        r12.lineToRelative(-0.85f, 0.85f);
        r12.lineToRelative(1.77f, 1.77f);
        r12.lineToRelative(0.85f, -0.85f);
        r12.curveTo(21.05f, 6.32f, 21.05f, 6.0f, 20.85f, 5.81f);
        r12.close();
        r12.moveTo(20.0f, 18.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(-7.0f);
        r12.curveToRelative(0.0f, -2.79f, 1.91f, -5.14f, 4.5f, -5.8f);
        r12.verticalLineTo(3.5f);
        r12.curveTo(10.5f, 2.67f, 11.17f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.verticalLineToRelative(0.7f);
        r12.curveToRelative(0.82f, 0.21f, 1.57f, 0.59f, 2.21f, 1.09f);
        r12.lineToRelative(-4.52f, 4.52f);
        r12.curveToRelative(-0.38f, 0.38f, -0.59f, 0.88f, -0.59f, 1.41f);
        r12.verticalLineTo(13.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(1.77f);
        r12.curveToRelative(0.53f, 0.0f, 1.04f, -0.21f, 1.41f, -0.59f);
        r12.lineTo(18.0f, 12.2f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveTo(19.55f, 17.0f, 20.0f, 17.45f, 20.0f, 18.0f);
        r12.close();
        r12.moveTo(10.0f, 20.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(10.0f, 21.1f, 10.0f, 20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _editNotifications = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
