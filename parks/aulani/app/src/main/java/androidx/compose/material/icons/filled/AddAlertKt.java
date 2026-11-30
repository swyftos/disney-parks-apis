package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: AddAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddAlert", "Landroidx/compose/material/icons/Icons$Filled;", "getAddAlert", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddAlertKt {
    private static ImageVector _addAlert;

    static {
    }

    public static final ImageVector getAddAlert(Icons.Filled r19) {
        ImageVector r0 = _addAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.AddAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.01f, 21.01f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 1.99f, 1.99f, 1.99f);
        r12.reflectiveCurveToRelative(1.99f, -0.89f, 1.99f, -1.99f);
        r12.horizontalLineToRelative(-3.98f);
        r12.close();
        r12.moveTo(18.88f, 16.82f);
        r12.lineTo(18.88f, 11.0f);
        r12.curveToRelative(0.0f, -3.25f, -2.25f, -5.97f, -5.29f, -6.69f);
        r12.verticalLineToRelative(-0.72f);
        r12.curveTo(13.59f, 2.71f, 12.88f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveToRelative(-1.59f, 0.71f, -1.59f, 1.59f);
        r12.verticalLineToRelative(0.72f);
        r12.curveTo(7.37f, 5.03f, 5.12f, 7.75f, 5.12f, 11.0f);
        r12.verticalLineToRelative(5.82f);
        r12.lineTo(3.0f, 18.94f);
        r12.lineTo(3.0f, 20.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.verticalLineToRelative(-1.06f);
        r12.lineToRelative(-2.12f, -2.12f);
        r12.close();
        r12.moveTo(16.0f, 13.01f);
        r12.horizontalLineToRelative(-3.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.lineTo(8.0f, 13.01f);
        r12.lineTo(8.0f, 11.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.lineTo(11.0f, 8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.verticalLineToRelative(2.01f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
