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
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AltRoute.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u001e\u0010\u0002\u001a\u00020\u0001*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"_altRoute", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AltRoute", "Landroidx/compose/material/icons/Icons$Rounded;", "getAltRoute$annotations", "(Landroidx/compose/material/icons/Icons$Rounded;)V", "getAltRoute", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AltRouteKt {
    private static ImageVector _altRoute;

    static {
    }

    @Deprecated(message = "Use the AutoMirrored version at Icons.AutoMirrored.Rounded.AltRoute", replaceWith = @ReplaceWith(expression = "Icons.AutoMirrored.Rounded.AltRoute", imports = {"androidx.compose.material.icons.automirrored.rounded.AltRoute"}))
    public static /* synthetic */ void getAltRoute$annotations(Icons.Rounded r0) {
    }

    public static final ImageVector getAltRoute(Icons.Rounded r19) {
        ImageVector r0 = _altRoute;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.AltRoute", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.78f, 11.16f);
        r12.lineToRelative(-1.42f, 1.42f);
        r12.curveToRelative(-0.68f, -0.69f, -1.34f, -1.58f, -1.79f, -2.94f);
        r12.lineToRelative(1.94f, -0.49f);
        r12.curveTo(8.83f, 10.04f, 9.28f, 10.65f, 9.78f, 11.16f);
        r12.close();
        r12.moveTo(10.15f, 5.15f);
        r12.lineTo(7.35f, 2.35f);
        r12.curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        r12.lineTo(3.85f, 5.15f);
        r12.curveTo(3.54f, 5.46f, 3.76f, 6.0f, 4.21f, 6.0f);
        r12.horizontalLineToRelative(1.81f);
        r12.curveTo(6.04f, 6.81f, 6.1f, 7.54f, 6.21f, 8.17f);
        r12.lineToRelative(1.94f, -0.49f);
        r12.curveTo(8.08f, 7.2f, 8.03f, 6.63f, 8.02f, 6.0f);
        r12.horizontalLineToRelative(1.78f);
        r12.curveTo(10.24f, 6.0f, 10.46f, 5.46f, 10.15f, 5.15f);
        r12.close();
        r12.moveTo(20.15f, 5.15f);
        r12.lineToRelative(-2.79f, -2.79f);
        r12.curveToRelative(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        r12.lineToRelative(-2.79f, 2.79f);
        r12.curveTo(13.54f, 5.46f, 13.76f, 6.0f, 14.21f, 6.0f);
        r12.horizontalLineToRelative(1.78f);
        r12.curveToRelative(-0.1f, 3.68f, -1.28f, 4.75f, -2.54f, 5.88f);
        r12.curveToRelative(-0.5f, 0.44f, -1.01f, 0.92f, -1.45f, 1.55f);
        r12.curveToRelative(-0.34f, -0.49f, -0.73f, -0.88f, -1.13f, -1.24f);
        r12.lineTo(9.46f, 13.6f);
        r12.curveTo(10.39f, 14.45f, 11.0f, 15.14f, 11.0f, 17.0f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        r12.curveToRelative(0.0f, -2.02f, 0.71f, -2.66f, 1.79f, -3.63f);
        r12.curveToRelative(1.38f, -1.24f, 3.08f, -2.78f, 3.2f, -7.37f);
        r12.horizontalLineToRelative(1.8f);
        r12.curveTo(20.24f, 6.0f, 20.46f, 5.46f, 20.15f, 5.15f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _altRoute = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
