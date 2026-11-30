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

/* JADX INFO: compiled from: Router.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_router", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Router", "Landroidx/compose/material/icons/Icons$Outlined;", "getRouter", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RouterKt {
    private static ImageVector _router;

    static {
    }

    public static final ImageVector getRouter(Icons.Outlined r19) {
        ImageVector r0 = _router;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Router", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 4.2f);
        r12.curveToRelative(1.5f, 0.0f, 3.0f, 0.6f, 4.2f, 1.7f);
        r12.lineToRelative(0.8f, -0.8f);
        r12.curveTo(19.6f, 3.7f, 17.8f, 3.0f, 16.0f, 3.0f);
        r12.reflectiveCurveToRelative(-3.6f, 0.7f, -5.0f, 2.1f);
        r12.lineToRelative(0.8f, 0.8f);
        r12.curveTo(13.0f, 4.8f, 14.5f, 4.2f, 16.0f, 4.2f);
        r12.close();
        r12.moveTo(12.7f, 6.7f);
        r12.lineToRelative(0.8f, 0.8f);
        r12.curveToRelative(0.7f, -0.7f, 1.6f, -1.0f, 2.5f, -1.0f);
        r12.reflectiveCurveToRelative(1.8f, 0.3f, 2.5f, 1.0f);
        r12.lineToRelative(0.8f, -0.8f);
        r12.curveToRelative(-0.9f, -0.9f, -2.1f, -1.4f, -3.3f, -1.4f);
        r12.reflectiveCurveToRelative(-2.4f, 0.5f, -3.3f, 1.4f);
        r12.close();
        r12.moveTo(19.0f, 13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(17.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.lineTo(5.0f, 13.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(19.0f, 19.0f);
        r12.lineTo(5.0f, 19.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineToRelative(4.0f);
        r12.close();
        r12.moveTo(6.0f, 16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(6.0f, 18.0f);
        r12.close();
        r12.moveTo(9.5f, 16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(13.0f, 16.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _router = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
