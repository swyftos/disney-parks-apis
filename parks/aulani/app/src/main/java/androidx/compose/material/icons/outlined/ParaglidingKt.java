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

/* JADX INFO: compiled from: Paragliding.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_paragliding", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Paragliding", "Landroidx/compose/material/icons/Icons$Outlined;", "getParagliding", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ParaglidingKt {
    private static ImageVector _paragliding;

    static {
    }

    public static final ImageVector getParagliding(Icons.Outlined r19) {
        ImageVector r0 = _paragliding;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Paragliding", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 17.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(14.0f, 16.1f, 13.1f, 17.0f, 12.0f, 17.0f);
        r12.close();
        r12.moveTo(15.48f, 17.94f);
        r12.curveTo(14.68f, 18.54f, 14.0f, 19.0f, 12.0f, 19.0f);
        r12.reflectiveCurveToRelative(-2.68f, -0.46f, -3.48f, -1.06f);
        r12.curveTo(8.04f, 17.55f, 7.0f, 16.76f, 7.0f, 14.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(0.0f, 2.7f, 0.93f, 4.41f, 2.3f, 5.5f);
        r12.curveToRelative(0.5f, 0.4f, 1.1f, 0.7f, 1.7f, 0.9f);
        r12.verticalLineTo(24.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-3.6f);
        r12.curveToRelative(0.6f, -0.2f, 1.2f, -0.5f, 1.7f, -0.9f);
        r12.curveToRelative(1.37f, -1.09f, 2.3f, -2.8f, 2.3f, -5.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveTo(17.0f, 16.76f, 15.96f, 17.55f, 15.48f, 17.94f);
        r12.close();
        r12.moveTo(23.0f, 4.25f);
        r12.verticalLineToRelative(3.49f);
        r12.curveToRelative(0.0f, 0.8f, -0.88f, 1.26f, -1.56f, 0.83f);
        r12.curveTo(21.3f, 8.48f, 21.16f, 8.39f, 21.0f, 8.31f);
        r12.lineTo(19.0f, 13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineToRelative(-1.5f, -6.28f);
        r12.curveTo(14.4f, 6.58f, 13.22f, 6.5f, 12.0f, 6.5f);
        r12.reflectiveCurveTo(9.6f, 6.58f, 8.5f, 6.72f);
        r12.lineTo(7.0f, 13.0f);
        r12.horizontalLineTo(5.0f);
        r12.lineTo(3.0f, 8.31f);
        r12.curveTo(2.84f, 8.39f, 2.7f, 8.48f, 2.56f, 8.57f);
        r12.curveTo(1.88f, 9.0f, 1.0f, 8.55f, 1.0f, 7.74f);
        r12.verticalLineTo(4.25f);
        r12.curveTo(1.0f, 1.9f, 5.92f, 0.0f, 12.0f, 0.0f);
        r12.reflectiveCurveTo(23.0f, 1.9f, 23.0f, 4.25f);
        r12.close();
        r12.moveTo(6.9f, 6.98f);
        r12.curveTo(5.97f, 7.17f, 5.12f, 7.41f, 4.37f, 7.69f);
        r12.lineToRelative(1.51f, 3.55f);
        r12.lineTo(6.9f, 6.98f);
        r12.close();
        r12.moveTo(19.63f, 7.69f);
        r12.curveToRelative(-0.75f, -0.28f, -1.6f, -0.52f, -2.53f, -0.71f);
        r12.lineToRelative(1.02f, 4.25f);
        r12.lineTo(19.63f, 7.69f);
        r12.close();
        r12.moveTo(21.0f, 4.31f);
        r12.curveTo(20.65f, 3.63f, 17.57f, 2.0f, 12.0f, 2.0f);
        r12.reflectiveCurveTo(3.35f, 3.63f, 3.0f, 4.31f);
        r12.verticalLineToRelative(1.77f);
        r12.curveTo(5.34f, 5.07f, 8.56f, 4.5f, 12.0f, 4.5f);
        r12.reflectiveCurveToRelative(6.66f, 0.57f, 9.0f, 1.58f);
        r12.verticalLineTo(4.31f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _paragliding = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
