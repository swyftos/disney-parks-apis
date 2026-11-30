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

/* JADX INFO: compiled from: Elderly.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_elderly", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Elderly", "Landroidx/compose/material/icons/Icons$Outlined;", "getElderly", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElderlyKt {
    private static ImageVector _elderly;

    static {
    }

    public static final ImageVector getElderly(Icons.Outlined r19) {
        ImageVector r0 = _elderly;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Elderly", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.5f, 5.5f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(12.4f, 5.5f, 13.5f, 5.5f);
        r12.close();
        r12.moveTo(20.0f, 12.5f);
        r12.verticalLineTo(23.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(12.5f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.reflectiveCurveTo(18.0f, 12.22f, 18.0f, 12.5f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-0.69f);
        r12.curveToRelative(-1.46f, -0.38f, -2.7f, -1.29f, -3.51f, -2.52f);
        r12.curveTo(13.18f, 11.16f, 13.0f, 12.07f, 13.0f, 13.0f);
        r12.curveToRelative(0.0f, 0.23f, 0.02f, 0.46f, 0.03f, 0.69f);
        r12.lineTo(15.0f, 16.5f);
        r12.verticalLineTo(23.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-5.0f);
        r12.lineToRelative(-1.78f, -2.54f);
        r12.lineTo(11.0f, 19.0f);
        r12.lineToRelative(-3.0f, 4.0f);
        r12.lineToRelative(-1.6f, -1.2f);
        r12.lineTo(9.0f, 18.33f);
        r12.verticalLineTo(13.0f);
        r12.curveToRelative(0.0f, -1.15f, 0.18f, -2.29f, 0.5f, -3.39f);
        r12.lineTo(8.0f, 10.46f);
        r12.verticalLineTo(14.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(9.3f);
        r12.lineToRelative(5.4f, -3.07f);
        r12.lineToRelative(0.0f, 0.01f);
        r12.curveToRelative(0.59f, -0.31f, 1.32f, -0.33f, 1.94f, 0.03f);
        r12.curveToRelative(0.36f, 0.21f, 0.63f, 0.51f, 0.8f, 0.85f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(0.79f, 1.67f);
        r12.curveTo(15.58f, 10.1f, 16.94f, 11.0f, 18.5f, 11.0f);
        r12.curveTo(19.33f, 11.0f, 20.0f, 11.67f, 20.0f, 12.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _elderly = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
