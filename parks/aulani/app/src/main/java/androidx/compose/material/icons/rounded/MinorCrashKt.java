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

/* JADX INFO: compiled from: MinorCrash.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_minorCrash", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MinorCrash", "Landroidx/compose/material/icons/Icons$Rounded;", "getMinorCrash", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MinorCrashKt {
    private static ImageVector _minorCrash;

    static {
    }

    public static final ImageVector getMinorCrash(Icons.Rounded r19) {
        ImageVector r0 = _minorCrash;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MinorCrash", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.5f, 24.0f);
        r12.curveToRelative(0.82f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-7.16f);
        r12.curveToRelative(0.0f, -0.22f, -0.04f, -0.45f, -0.11f, -0.66f);
        r12.lineToRelative(-1.97f, -5.67f);
        r12.curveTo(18.72f, 8.42f, 18.16f, 8.0f, 17.5f, 8.0f);
        r12.horizontalLineToRelative(-11.0f);
        r12.curveTo(5.84f, 8.0f, 5.29f, 8.42f, 5.08f, 9.01f);
        r12.lineToRelative(-1.97f, 5.67f);
        r12.curveTo(3.04f, 14.89f, 3.0f, 15.11f, 3.0f, 15.34f);
        r12.verticalLineToRelative(7.16f);
        r12.curveTo(3.0f, 23.33f, 3.68f, 24.0f, 4.5f, 24.0f);
        r12.reflectiveCurveTo(6.0f, 23.33f, 6.0f, 22.5f);
        r12.verticalLineTo(22.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(0.5f);
        r12.curveTo(18.0f, 23.33f, 18.67f, 24.0f, 19.5f, 24.0f);
        r12.close();
        r12.moveTo(6.85f, 10.0f);
        r12.horizontalLineToRelative(10.29f);
        r12.lineToRelative(1.04f, 3.0f);
        r12.horizontalLineTo(5.81f);
        r12.lineTo(6.85f, 10.0f);
        r12.close();
        r12.moveTo(6.0f, 17.5f);
        r12.curveTo(6.0f, 16.67f, 6.67f, 16.0f, 7.5f, 16.0f);
        r12.reflectiveCurveTo(9.0f, 16.67f, 9.0f, 17.5f);
        r12.reflectiveCurveTo(8.33f, 19.0f, 7.5f, 19.0f);
        r12.reflectiveCurveTo(6.0f, 18.33f, 6.0f, 17.5f);
        r12.close();
        r12.moveTo(15.0f, 17.5f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(17.33f, 19.0f, 16.5f, 19.0f);
        r12.reflectiveCurveTo(15.0f, 18.33f, 15.0f, 17.5f);
        r12.close();
        r12.moveTo(8.71f, 5.71f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(5.71f, 4.12f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.reflectiveCurveToRelative(1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(1.59f, 1.59f);
        r12.curveTo(9.1f, 4.68f, 9.1f, 5.32f, 8.71f, 5.71f);
        r12.close();
        r12.moveTo(18.29f, 2.71f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(-1.59f, 1.59f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.reflectiveCurveToRelative(-0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(1.59f, -1.59f);
        r12.curveTo(17.27f, 2.32f, 17.9f, 2.32f, 18.29f, 2.71f);
        r12.close();
        r12.moveTo(12.0f, 5.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveTo(13.0f, 4.55f, 12.55f, 5.0f, 12.0f, 5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _minorCrash = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
