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

/* JADX INFO: compiled from: DesignServices.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_designServices", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DesignServices", "Landroidx/compose/material/icons/Icons$Outlined;", "getDesignServices", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DesignServicesKt {
    private static ImageVector _designServices;

    static {
    }

    public static final ImageVector getDesignServices(Icons.Outlined r19) {
        ImageVector r0 = _designServices;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DesignServices", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.97f, 7.27f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-2.83f, -2.83f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-4.49f, 4.49f);
        r12.lineTo(8.35f, 3.63f);
        r12.curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0.0f);
        r12.lineToRelative(-1.9f, 1.9f);
        r12.curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0.0f, 2.83f);
        r12.lineToRelative(3.89f, 3.89f);
        r12.lineTo(3.0f, 16.76f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(4.24f);
        r12.lineToRelative(4.52f, -4.52f);
        r12.lineToRelative(3.89f, 3.89f);
        r12.curveToRelative(0.95f, 0.95f, 2.23f, 0.6f, 2.83f, 0.0f);
        r12.lineToRelative(1.9f, -1.9f);
        r12.curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0.0f, -2.83f);
        r12.lineToRelative(-3.89f, -3.89f);
        r12.lineTo(20.97f, 7.27f);
        r12.close();
        r12.moveTo(5.04f, 6.94f);
        r12.lineToRelative(1.89f, -1.9f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.lineToRelative(1.27f, 1.27f);
        r12.lineTo(7.02f, 7.5f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(1.19f, -1.19f);
        r12.lineToRelative(1.2f, 1.2f);
        r12.lineToRelative(-1.9f, 1.9f);
        r12.lineTo(5.04f, 6.94f);
        r12.close();
        r12.moveTo(16.27f, 14.38f);
        r12.lineToRelative(-1.19f, 1.19f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(1.19f, -1.19f);
        r12.lineToRelative(1.27f, 1.27f);
        r12.lineToRelative(-1.9f, 1.9f);
        r12.lineToRelative(-3.89f, -3.89f);
        r12.lineToRelative(1.9f, -1.9f);
        r12.lineTo(16.27f, 14.38f);
        r12.close();
        r12.moveTo(6.41f, 19.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-1.41f);
        r12.lineToRelative(9.61f, -9.61f);
        r12.lineToRelative(1.3f, 1.3f);
        r12.lineToRelative(0.11f, 0.11f);
        r12.lineTo(6.41f, 19.0f);
        r12.close();
        r12.moveTo(16.02f, 6.56f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.lineTo(16.02f, 6.56f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _designServices = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
