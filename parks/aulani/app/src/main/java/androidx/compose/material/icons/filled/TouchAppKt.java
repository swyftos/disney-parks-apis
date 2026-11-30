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

/* JADX INFO: compiled from: TouchApp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_touchApp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TouchApp", "Landroidx/compose/material/icons/Icons$Filled;", "getTouchApp", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TouchAppKt {
    private static ImageVector _touchApp;

    static {
    }

    public static final ImageVector getTouchApp(Icons.Filled r19) {
        ImageVector r0 = _touchApp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.TouchApp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 11.24f);
        r12.verticalLineTo(7.5f);
        r12.curveTo(9.0f, 6.12f, 10.12f, 5.0f, 11.5f, 5.0f);
        r12.reflectiveCurveTo(14.0f, 6.12f, 14.0f, 7.5f);
        r12.verticalLineToRelative(3.74f);
        r12.curveToRelative(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
        r12.curveTo(16.0f, 5.01f, 13.99f, 3.0f, 11.5f, 3.0f);
        r12.reflectiveCurveTo(7.0f, 5.01f, 7.0f, 7.5f);
        r12.curveTo(7.0f, 9.06f, 7.79f, 10.43f, 9.0f, 11.24f);
        r12.close();
        r12.moveTo(18.84f, 15.87f);
        r12.lineToRelative(-4.54f, -2.26f);
        r12.curveToRelative(-0.17f, -0.07f, -0.35f, -0.11f, -0.54f, -0.11f);
        r12.horizontalLineTo(13.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.curveTo(13.0f, 6.67f, 12.33f, 6.0f, 11.5f, 6.0f);
        r12.reflectiveCurveTo(10.0f, 6.67f, 10.0f, 7.5f);
        r12.verticalLineToRelative(10.74f);
        r12.curveToRelative(-3.6f, -0.76f, -3.54f, -0.75f, -3.67f, -0.75f);
        r12.curveToRelative(-0.31f, 0.0f, -0.59f, 0.13f, -0.79f, 0.33f);
        r12.lineToRelative(-0.79f, 0.8f);
        r12.lineToRelative(4.94f, 4.94f);
        r12.curveTo(9.96f, 23.83f, 10.34f, 24.0f, 10.75f, 24.0f);
        r12.horizontalLineToRelative(6.79f);
        r12.curveToRelative(0.75f, 0.0f, 1.33f, -0.55f, 1.44f, -1.28f);
        r12.lineToRelative(0.75f, -5.27f);
        r12.curveToRelative(0.01f, -0.07f, 0.02f, -0.14f, 0.02f, -0.2f);
        r12.curveTo(19.75f, 16.63f, 19.37f, 16.09f, 18.84f, 15.87f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _touchApp = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
