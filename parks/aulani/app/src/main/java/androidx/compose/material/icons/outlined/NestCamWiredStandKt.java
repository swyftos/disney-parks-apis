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

/* JADX INFO: compiled from: NestCamWiredStand.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_nestCamWiredStand", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NestCamWiredStand", "Landroidx/compose/material/icons/Icons$Outlined;", "getNestCamWiredStand", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NestCamWiredStandKt {
    private static ImageVector _nestCamWiredStand;

    static {
    }

    public static final ImageVector getNestCamWiredStand(Icons.Outlined r19) {
        ImageVector r0 = _nestCamWiredStand;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NestCamWiredStand", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 1.0f);
        r12.curveToRelative(-0.15f, 0.0f, 0.11f, -0.02f, -4.28f, 0.42f);
        r12.curveTo(8.47f, 1.75f, 6.0f, 4.48f, 6.0f, 7.75f);
        r12.reflectiveCurveToRelative(2.47f, 6.0f, 5.72f, 6.33f);
        r12.lineToRelative(1.9f, 0.19f);
        r12.lineToRelative(-0.56f, 0.85f);
        r12.curveTo(12.71f, 15.04f, 12.36f, 15.0f, 12.0f, 15.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -1.67f, -0.83f, -3.15f, -2.09f, -4.06f);
        r12.lineToRelative(0.97f, -1.45f);
        r12.curveToRelative(0.04f, 0.0f, 0.09f, 0.01f, 0.13f, 0.01f);
        r12.curveToRelative(1.09f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        r12.verticalLineTo(3.0f);
        r12.curveTo(18.0f, 1.89f, 17.09f, 1.0f, 16.0f, 1.0f);
        r12.close();
        r12.moveTo(15.0f, 21.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -1.65f, 1.35f, -3.0f, 3.0f, -3.0f);
        r12.curveToRelative(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(8.0f, 7.75f);
        r12.curveToRelative(0.0f, -2.25f, 1.69f, -4.11f, 3.92f, -4.34f);
        r12.lineTo(16.0f, 3.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.lineToRelative(0.03f, 9.5f);
        r12.lineToRelative(-4.11f, -0.42f);
        r12.curveTo(9.69f, 11.86f, 8.0f, 10.0f, 8.0f, 7.75f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _nestCamWiredStand = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
