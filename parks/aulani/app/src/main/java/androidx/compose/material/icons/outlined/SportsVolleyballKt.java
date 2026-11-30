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

/* JADX INFO: compiled from: SportsVolleyball.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsVolleyball", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsVolleyball", "Landroidx/compose/material/icons/Icons$Outlined;", "getSportsVolleyball", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsVolleyballKt {
    private static ImageVector _sportsVolleyball;

    static {
    }

    public static final ImageVector getSportsVolleyball(Icons.Outlined r19) {
        ImageVector r0 = _sportsVolleyball;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SportsVolleyball", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        r12.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r12.curveTo(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(13.0f, 4.07f);
        r12.curveToRelative(3.07f, 0.38f, 5.57f, 2.52f, 6.54f, 5.36f);
        r12.lineTo(13.0f, 5.65f);
        r12.verticalLineTo(4.07f);
        r12.close();
        r12.moveTo(8.0f, 5.08f);
        r12.curveToRelative(1.18f, -0.69f, 3.33f, -1.06f, 3.0f, -1.02f);
        r12.verticalLineToRelative(7.35f);
        r12.lineToRelative(-3.0f, 1.73f);
        r12.verticalLineTo(5.08f);
        r12.close();
        r12.moveTo(4.63f, 15.1f);
        r12.curveTo(4.23f, 14.14f, 4.0f, 13.1f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.02f, 0.76f, -3.86f, 2.0f, -5.27f);
        r12.verticalLineToRelative(7.58f);
        r12.lineTo(4.63f, 15.1f);
        r12.close();
        r12.moveTo(5.64f, 16.83f);
        r12.lineTo(12.0f, 13.15f);
        r12.lineToRelative(3.0f, 1.73f);
        r12.lineToRelative(-6.98f, 4.03f);
        r12.curveTo(7.09f, 18.38f, 6.28f, 17.68f, 5.64f, 16.83f);
        r12.close();
        r12.moveTo(10.42f, 19.84f);
        r12.moveTo(12.0f, 20.0f);
        r12.curveToRelative(-0.54f, 0.0f, -1.07f, -0.06f, -1.58f, -0.16f);
        r12.lineToRelative(6.58f, -3.8f);
        r12.lineToRelative(1.36f, 0.78f);
        r12.curveTo(16.9f, 18.75f, 14.6f, 20.0f, 12.0f, 20.0f);
        r12.close();
        r12.moveTo(13.0f, 11.42f);
        r12.verticalLineTo(7.96f);
        r12.lineToRelative(7.0f, 4.05f);
        r12.curveToRelative(0.0f, 1.1f, -0.23f, 2.14f, -0.63f, 3.09f);
        r12.lineTo(13.0f, 11.42f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsVolleyball = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
