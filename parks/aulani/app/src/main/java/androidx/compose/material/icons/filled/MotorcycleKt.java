package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: Motorcycle.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_motorcycle", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Motorcycle", "Landroidx/compose/material/icons/Icons$Filled;", "getMotorcycle", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MotorcycleKt {
    private static ImageVector _motorcycle;

    static {
    }

    public static final ImageVector getMotorcycle(Icons.Filled r19) {
        ImageVector r0 = _motorcycle;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Motorcycle", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.5f, 10.0f);
        r12.curveToRelative(-0.03f, 0.0f, -0.05f, 0.01f, -0.08f, 0.01f);
        r12.lineTo(13.41f, 6.0f);
        r12.lineTo(9.0f, 6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(3.59f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineToRelative(-8.1f);
        r12.curveTo(4.01f, 10.0f, 2.0f, 12.02f, 2.0f, 14.5f);
        r12.curveTo(2.0f, 16.99f, 4.01f, 19.0f, 6.5f, 19.0f);
        r12.curveToRelative(2.22f, 0.0f, 4.06f, -1.62f, 4.42f, -3.73f);
        r12.lineTo(13.04f, 14.0f);
        r12.curveToRelative(-0.02f, 0.17f, -0.04f, 0.33f, -0.04f, 0.5f);
        r12.curveToRelative(0.0f, 2.49f, 2.01f, 4.5f, 4.5f, 4.5f);
        r12.reflectiveCurveToRelative(4.5f, -2.01f, 4.5f, -4.5f);
        r12.reflectiveCurveToRelative(-2.01f, -4.5f, -4.5f, -4.5f);
        r12.close();
        r12.moveTo(8.84f, 15.26f);
        r12.curveTo(8.52f, 16.27f, 7.58f, 17.0f, 6.47f, 17.0f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        r12.reflectiveCurveTo(5.09f, 12.0f, 6.47f, 12.0f);
        r12.curveToRelative(1.12f, 0.0f, 2.05f, 0.74f, 2.37f, 1.75f);
        r12.lineTo(6.0f, 13.75f);
        r12.verticalLineToRelative(1.5f);
        r12.lineToRelative(2.84f, 0.01f);
        r12.close();
        r12.moveTo(17.47f, 17.0f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        r12.reflectiveCurveToRelative(1.12f, -2.5f, 2.5f, -2.5f);
        r12.reflectiveCurveToRelative(2.5f, 1.12f, 2.5f, 2.5f);
        r12.reflectiveCurveToRelative(-1.12f, 2.5f, -2.5f, 2.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _motorcycle = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
