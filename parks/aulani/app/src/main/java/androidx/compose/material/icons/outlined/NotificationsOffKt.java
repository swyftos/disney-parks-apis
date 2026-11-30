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

/* JADX INFO: compiled from: NotificationsOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_notificationsOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NotificationsOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getNotificationsOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NotificationsOffKt {
    private static ImageVector _notificationsOff;

    static {
    }

    public static final ImageVector getNotificationsOff(Icons.Outlined r19) {
        ImageVector r0 = _notificationsOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NotificationsOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 22.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.close();
        r12.moveTo(12.0f, 6.5f);
        r12.curveToRelative(2.49f, 0.0f, 4.0f, 2.02f, 4.0f, 4.5f);
        r12.verticalLineToRelative(0.1f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(18.0f, 11.0f);
        r12.curveToRelative(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
        r12.lineTo(13.5f, 4.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(-1.5f, 0.67f, -1.5f, 1.5f);
        r12.verticalLineToRelative(0.68f);
        r12.curveToRelative(-0.24f, 0.06f, -0.47f, 0.15f, -0.69f, 0.23f);
        r12.lineToRelative(1.64f, 1.64f);
        r12.curveToRelative(0.18f, -0.02f, 0.36f, -0.05f, 0.55f, -0.05f);
        r12.close();
        r12.moveTo(5.41f, 3.35f);
        r12.lineTo(4.0f, 4.76f);
        r12.lineToRelative(2.81f, 2.81f);
        r12.curveTo(6.29f, 8.57f, 6.0f, 9.74f, 6.0f, 11.0f);
        r12.verticalLineToRelative(5.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(14.24f);
        r12.lineToRelative(1.74f, 1.74f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(5.41f, 3.35f);
        r12.close();
        r12.moveTo(16.0f, 17.0f);
        r12.lineTo(8.0f, 17.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.curveToRelative(0.0f, -0.68f, 0.12f, -1.32f, 0.34f, -1.9f);
        r12.lineTo(16.0f, 16.76f);
        r12.lineTo(16.0f, 17.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _notificationsOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
