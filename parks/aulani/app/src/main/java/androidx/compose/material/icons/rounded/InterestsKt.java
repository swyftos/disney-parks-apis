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

/* JADX INFO: compiled from: Interests.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_interests", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Interests", "Landroidx/compose/material/icons/Icons$Rounded;", "getInterests", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InterestsKt {
    private static ImageVector _interests;

    static {
    }

    public static final ImageVector getInterests(Icons.Rounded r19) {
        ImageVector r0 = _interests;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Interests", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.02f, 13.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.reflectiveCurveTo(9.23f, 13.0f, 7.02f, 13.0f);
        r12.close();
        r12.moveTo(13.0f, 14.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.curveTo(13.45f, 13.0f, 13.0f, 13.45f, 13.0f, 14.0f);
        r12.close();
        r12.moveTo(6.13f, 3.57f);
        r12.lineToRelative(-3.3f, 5.94f);
        r12.curveTo(2.46f, 10.18f, 2.94f, 11.0f, 3.7f, 11.0f);
        r12.horizontalLineToRelative(6.6f);
        r12.curveToRelative(0.76f, 0.0f, 1.24f, -0.82f, 0.87f, -1.49f);
        r12.lineToRelative(-3.3f, -5.94f);
        r12.curveTo(7.49f, 2.89f, 6.51f, 2.89f, 6.13f, 3.57f);
        r12.close();
        r12.moveTo(19.25f, 2.5f);
        r12.curveToRelative(-1.06f, 0.0f, -1.81f, 0.56f, -2.25f, 1.17f);
        r12.curveToRelative(-0.44f, -0.61f, -1.19f, -1.17f, -2.25f, -1.17f);
        r12.curveTo(13.19f, 2.5f, 12.0f, 3.78f, 12.0f, 5.25f);
        r12.curveToRelative(0.0f, 1.83f, 2.03f, 3.17f, 4.35f, 5.18f);
        r12.curveToRelative(0.37f, 0.32f, 0.92f, 0.32f, 1.3f, 0.0f);
        r12.curveTo(19.97f, 8.42f, 22.0f, 7.08f, 22.0f, 5.25f);
        r12.curveTo(22.0f, 3.78f, 20.81f, 2.5f, 19.25f, 2.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _interests = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
