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

/* JADX INFO: compiled from: SportsSoccer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsSoccer", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsSoccer", "Landroidx/compose/material/icons/Icons$Outlined;", "getSportsSoccer", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsSoccerKt {
    private static ImageVector _sportsSoccer;

    static {
    }

    public static final ImageVector getSportsSoccer(Icons.Outlined r19) {
        ImageVector r0 = _sportsSoccer;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.SportsSoccer", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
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
        r12.moveTo(13.0f, 5.3f);
        r12.lineToRelative(1.35f, -0.95f);
        r12.curveToRelative(1.82f, 0.56f, 3.37f, 1.76f, 4.38f, 3.34f);
        r12.lineToRelative(-0.39f, 1.34f);
        r12.lineToRelative(-1.35f, 0.46f);
        r12.lineTo(13.0f, 6.7f);
        r12.verticalLineTo(5.3f);
        r12.close();
        r12.moveTo(9.65f, 4.35f);
        r12.lineTo(11.0f, 5.3f);
        r12.verticalLineToRelative(1.4f);
        r12.lineTo(7.01f, 9.49f);
        r12.lineTo(5.66f, 9.03f);
        r12.lineTo(5.27f, 7.69f);
        r12.curveTo(6.28f, 6.12f, 7.83f, 4.92f, 9.65f, 4.35f);
        r12.close();
        r12.moveTo(7.08f, 17.11f);
        r12.lineToRelative(-1.14f, 0.1f);
        r12.curveTo(4.73f, 15.81f, 4.0f, 13.99f, 4.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.12f, 0.01f, -0.23f, 0.02f, -0.35f);
        r12.lineToRelative(1.0f, -0.73f);
        r12.lineTo(6.4f, 11.4f);
        r12.lineToRelative(1.46f, 4.34f);
        r12.lineTo(7.08f, 17.11f);
        r12.close();
        r12.moveTo(14.5f, 19.59f);
        r12.curveTo(13.71f, 19.85f, 12.87f, 20.0f, 12.0f, 20.0f);
        r12.reflectiveCurveToRelative(-1.71f, -0.15f, -2.5f, -0.41f);
        r12.lineToRelative(-0.69f, -1.49f);
        r12.lineTo(9.45f, 17.0f);
        r12.horizontalLineToRelative(5.11f);
        r12.lineToRelative(0.64f, 1.11f);
        r12.lineTo(14.5f, 19.59f);
        r12.close();
        r12.moveTo(14.27f, 15.0f);
        r12.horizontalLineTo(9.73f);
        r12.lineToRelative(-1.35f, -4.02f);
        r12.lineTo(12.0f, 8.44f);
        r12.lineToRelative(3.63f, 2.54f);
        r12.lineTo(14.27f, 15.0f);
        r12.close();
        r12.moveTo(18.06f, 17.21f);
        r12.lineToRelative(-1.14f, -0.1f);
        r12.lineToRelative(-0.79f, -1.37f);
        r12.lineToRelative(1.46f, -4.34f);
        r12.lineToRelative(1.39f, -0.47f);
        r12.lineToRelative(1.0f, 0.73f);
        r12.curveTo(19.99f, 11.77f, 20.0f, 11.88f, 20.0f, 12.0f);
        r12.curveTo(20.0f, 13.99f, 19.27f, 15.81f, 18.06f, 17.21f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsSoccer = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
