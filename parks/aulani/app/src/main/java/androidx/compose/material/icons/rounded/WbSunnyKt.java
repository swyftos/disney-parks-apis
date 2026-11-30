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

/* JADX INFO: compiled from: WbSunny.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_wbSunny", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WbSunny", "Landroidx/compose/material/icons/Icons$Rounded;", "getWbSunny", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WbSunnyKt {
    private static ImageVector _wbSunny;

    static {
    }

    public static final ImageVector getWbSunny(Icons.Rounded r19) {
        ImageVector r0 = _wbSunny;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.WbSunny", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.05f, 4.14f);
        r12.lineToRelative(-0.39f, -0.39f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.38f, -1.4f, 0.0f);
        r12.lineToRelative(-0.01f, 0.01f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.4f);
        r12.lineToRelative(0.39f, 0.39f);
        r12.curveToRelative(0.39f, 0.39f, 1.01f, 0.39f, 1.4f, 0.0f);
        r12.lineToRelative(0.01f, -0.01f);
        r12.curveToRelative(0.39f, -0.38f, 0.39f, -1.02f, 0.0f, -1.4f);
        r12.close();
        r12.moveTo(3.01f, 10.5f);
        r12.lineTo(1.99f, 10.5f);
        r12.curveToRelative(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        r12.verticalLineToRelative(0.01f);
        r12.curveToRelative(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        r12.lineTo(3.0f, 12.49f);
        r12.curveToRelative(0.56f, 0.01f, 1.0f, -0.43f, 1.0f, -0.98f);
        r12.verticalLineToRelative(-0.01f);
        r12.curveToRelative(0.0f, -0.56f, -0.44f, -1.0f, -0.99f, -1.0f);
        r12.close();
        r12.moveTo(12.01f, 0.55f);
        r12.lineTo(12.0f, 0.55f);
        r12.curveToRelative(-0.56f, 0.0f, -1.0f, 0.44f, -1.0f, 0.99f);
        r12.verticalLineToRelative(0.96f);
        r12.curveToRelative(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        r12.lineTo(12.0f, 3.49f);
        r12.curveToRelative(0.56f, 0.01f, 1.0f, -0.43f, 1.0f, -0.98f);
        r12.verticalLineToRelative(-0.97f);
        r12.curveToRelative(0.0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f);
        r12.close();
        r12.moveTo(19.75f, 3.76f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, -0.01f);
        r12.lineToRelative(-0.39f, 0.39f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.4f);
        r12.lineToRelative(0.01f, 0.01f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.4f, 0.0f);
        r12.lineToRelative(0.39f, -0.39f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.01f, 0.0f, -1.4f);
        r12.close();
        r12.moveTo(17.94f, 18.86f);
        r12.lineToRelative(0.39f, 0.39f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-0.39f, -0.39f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.38f, -1.4f, 0.0f);
        r12.curveToRelative(-0.4f, 0.4f, -0.4f, 1.02f, -0.01f, 1.41f);
        r12.close();
        r12.moveTo(20.0f, 11.49f);
        r12.verticalLineToRelative(0.01f);
        r12.curveToRelative(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        r12.lineTo(22.0f, 12.49f);
        r12.curveToRelative(0.55f, 0.0f, 0.99f, -0.44f, 0.99f, -0.99f);
        r12.verticalLineToRelative(-0.01f);
        r12.curveToRelative(0.0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f);
        r12.horizontalLineToRelative(-1.01f);
        r12.curveToRelative(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        r12.close();
        r12.moveTo(12.0f, 5.5f);
        r12.curveToRelative(-3.31f, 0.0f, -6.0f, 2.69f, -6.0f, 6.0f);
        r12.reflectiveCurveToRelative(2.69f, 6.0f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r12.reflectiveCurveToRelative(-2.69f, -6.0f, -6.0f, -6.0f);
        r12.close();
        r12.moveTo(11.99f, 22.45f);
        r12.lineTo(12.0f, 22.45f);
        r12.curveToRelative(0.55f, 0.0f, 0.99f, -0.44f, 0.99f, -0.99f);
        r12.verticalLineToRelative(-0.96f);
        r12.curveToRelative(0.0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f);
        r12.horizontalLineToRelative(-0.01f);
        r12.curveToRelative(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        r12.verticalLineToRelative(0.96f);
        r12.curveToRelative(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        r12.close();
        r12.moveTo(4.25f, 19.24f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.39f, -0.39f);
        r12.curveToRelative(0.39f, -0.39f, 0.38f, -1.02f, 0.0f, -1.4f);
        r12.lineToRelative(-0.01f, -0.01f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-0.39f, 0.39f);
        r12.curveToRelative(-0.38f, 0.4f, -0.38f, 1.02f, 0.01f, 1.41f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _wbSunny = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
