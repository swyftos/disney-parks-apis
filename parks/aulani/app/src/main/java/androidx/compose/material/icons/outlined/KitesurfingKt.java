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

/* JADX INFO: compiled from: Kitesurfing.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_kitesurfing", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Kitesurfing", "Landroidx/compose/material/icons/Icons$Outlined;", "getKitesurfing", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KitesurfingKt {
    private static ImageVector _kitesurfing;

    static {
    }

    public static final ImageVector getKitesurfing(Icons.Outlined r19) {
        ImageVector r0 = _kitesurfing;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Kitesurfing", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.0f, 3.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(6.0f, 4.1f, 6.0f, 3.0f);
        r12.close();
        r12.moveTo(20.06f, 1.0f);
        r12.horizontalLineToRelative(-2.12f);
        r12.lineTo(15.5f, 3.44f);
        r12.lineToRelative(1.06f, 1.06f);
        r12.lineTo(20.06f, 1.0f);
        r12.close();
        r12.moveTo(22.0f, 23.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-1.04f, 0.0f, -2.08f, -0.35f, -3.0f, -1.0f);
        r12.curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6.0f, 0.0f);
        r12.curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6.0f, 0.0f);
        r12.curveToRelative(-0.91f, 0.65f, -1.96f, 1.0f, -3.0f, 1.0f);
        r12.horizontalLineTo(2.0f);
        r12.lineToRelative(0.0f, 2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.03f, 0.0f, 2.05f, -0.25f, 3.0f, -0.75f);
        r12.curveToRelative(1.89f, 1.0f, 4.11f, 1.0f, 6.0f, 0.0f);
        r12.curveToRelative(1.89f, 1.0f, 4.11f, 1.0f, 6.0f, 0.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.95f, 0.5f, 1.97f, 0.75f, 3.0f, 0.75f);
        r12.horizontalLineTo(22.0f);
        r12.close();
        r12.moveTo(21.0f, 13.28f);
        r12.curveToRelative(0.0f, 1.44f, -2.19f, 3.62f, -5.04f, 5.58f);
        r12.curveTo(15.65f, 18.95f, 15.33f, 19.0f, 15.0f, 19.0f);
        r12.curveToRelative(-1.2f, 0.0f, -2.27f, -0.66f, -3.0f, -1.5f);
        r12.curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3.0f, 1.5f);
        r12.curveToRelative(-0.94f, 0.0f, -1.81f, -0.41f, -2.49f, -0.99f);
        r12.curveToRelative(0.46f, -0.39f, 0.96f, -0.78f, 1.49f, -1.17f);
        r12.lineToRelative(-1.55f, -2.97f);
        r12.curveTo(6.15f, 13.3f, 6.0f, 12.64f, 6.0f, 12.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.63f, -0.56f, 3.54f, -1.46f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.curveTo(14.68f, 7.21f, 12.93f, 8.0f, 11.0f, 8.0f);
        r12.horizontalLineTo(9.6f);
        r12.lineToRelative(0.0f, 3.5f);
        r12.horizontalLineToRelative(2.8f);
        r12.lineToRelative(1.69f, 1.88f);
        r12.curveToRelative(1.95f, -0.84f, 3.77f, -1.38f, 5.06f, -1.38f);
        r12.curveTo(19.99f, 12.0f, 21.0f, 12.25f, 21.0f, 13.28f);
        r12.close();
        r12.moveTo(12.2f, 14.27f);
        r12.lineToRelative(-0.7f, -0.77f);
        r12.lineTo(9.0f, 13.6f);
        r12.lineToRelative(0.83f, 2.01f);
        r12.curveTo(10.42f, 15.23f, 11.64f, 14.55f, 12.2f, 14.27f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _kitesurfing = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
