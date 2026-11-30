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

/* JADX INFO: compiled from: Toys.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_toys", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Toys", "Landroidx/compose/material/icons/Icons$Rounded;", "getToys", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ToysKt {
    private static ImageVector _toys;

    static {
    }

    public static final ImageVector getToys(Icons.Rounded r19) {
        ImageVector r0 = _toys;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Toys", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 14.0f);
        r12.curveToRelative(0.0f, -1.95f, -1.4f, -3.57f, -3.25f, -3.92f);
        r12.lineTo(17.4f, 6.05f);
        r12.curveTo(17.0f, 4.82f, 15.85f, 4.0f, 14.56f, 4.0f);
        r12.horizontalLineTo(9.44f);
        r12.curveTo(8.15f, 4.0f, 7.0f, 4.82f, 6.6f, 6.05f);
        r12.lineTo(5.81f, 8.4f);
        r12.lineTo(4.41f, 7.0f);
        r12.lineToRelative(0.29f, -0.29f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-2.0f, 2.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineTo(3.0f, 8.41f);
        r12.lineToRelative(1.79f, 1.79f);
        r12.curveTo(3.18f, 10.72f, 2.0f, 12.22f, 2.0f, 14.0f);
        r12.curveToRelative(0.0f, 1.5f, 0.83f, 2.79f, 2.05f, 3.48f);
        r12.curveTo(4.28f, 18.9f, 5.51f, 20.0f, 7.0f, 20.0f);
        r12.curveToRelative(1.3f, 0.0f, 2.4f, -0.84f, 2.82f, -2.0f);
        r12.horizontalLineToRelative(4.37f);
        r12.curveToRelative(0.41f, 1.16f, 1.51f, 2.0f, 2.82f, 2.0f);
        r12.curveToRelative(1.49f, 0.0f, 2.72f, -1.1f, 2.95f, -2.52f);
        r12.curveTo(21.17f, 16.79f, 22.0f, 15.5f, 22.0f, 14.0f);
        r12.close();
        r12.moveTo(7.0f, 18.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(7.55f, 18.0f, 7.0f, 18.0f);
        r12.close();
        r12.moveTo(11.0f, 10.0f);
        r12.horizontalLineTo(7.41f);
        r12.lineTo(7.39f, 9.98f);
        r12.lineToRelative(1.1f, -3.3f);
        r12.curveTo(8.63f, 6.27f, 9.01f, 6.0f, 9.44f, 6.0f);
        r12.horizontalLineTo(11.0f);
        r12.verticalLineTo(10.0f);
        r12.close();
        r12.moveTo(13.0f, 6.0f);
        r12.horizontalLineToRelative(1.56f);
        r12.curveToRelative(0.43f, 0.0f, 0.81f, 0.27f, 0.95f, 0.68f);
        r12.lineTo(16.61f, 10.0f);
        r12.horizontalLineTo(13.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(17.55f, 18.0f, 17.0f, 18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _toys = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
