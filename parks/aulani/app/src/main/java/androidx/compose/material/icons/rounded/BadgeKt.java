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

/* JADX INFO: compiled from: Badge.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_badge", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Badge", "Landroidx/compose/material/icons/Icons$Rounded;", "getBadge", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BadgeKt {
    private static ImageVector _badge;

    static {
    }

    public static final ImageVector getBadge(Icons.Rounded r19) {
        ImageVector r0 = _badge;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Badge", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 7.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveTo(9.9f, 2.0f, 9.0f, 2.9f, 9.0f, 4.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 7.0f, 2.0f, 7.9f, 2.0f, 9.0f);
        r12.verticalLineToRelative(11.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(9.0f);
        r12.curveTo(22.0f, 7.9f, 21.1f, 7.0f, 20.0f, 7.0f);
        r12.close();
        r12.moveTo(9.0f, 12.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f);
        r12.curveTo(7.5f, 12.67f, 8.17f, 12.0f, 9.0f, 12.0f);
        r12.close();
        r12.moveTo(12.0f, 18.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(-0.43f);
        r12.curveToRelative(0.0f, -0.6f, 0.36f, -1.15f, 0.92f, -1.39f);
        r12.curveTo(7.56f, 15.9f, 8.26f, 15.75f, 9.0f, 15.75f);
        r12.reflectiveCurveToRelative(1.44f, 0.15f, 2.08f, 0.43f);
        r12.curveToRelative(0.55f, 0.24f, 0.92f, 0.78f, 0.92f, 1.39f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(13.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(17.25f, 16.5f);
        r12.horizontalLineToRelative(-2.5f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(18.0f, 16.16f, 17.66f, 16.5f, 17.25f, 16.5f);
        r12.close();
        r12.moveTo(17.25f, 13.5f);
        r12.horizontalLineToRelative(-2.5f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(18.0f, 13.16f, 17.66f, 13.5f, 17.25f, 13.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _badge = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
