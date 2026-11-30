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

/* JADX INFO: compiled from: SmartScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_smartScreen", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SmartScreen", "Landroidx/compose/material/icons/Icons$Rounded;", "getSmartScreen", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SmartScreenKt {
    private static ImageVector _smartScreen;

    static {
    }

    public static final ImageVector getSmartScreen(Icons.Rounded r19) {
        ImageVector r0 = _smartScreen;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SmartScreen", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 5.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveTo(1.9f, 5.0f, 1.0f, 5.9f, 1.0f, 7.0f);
        r12.verticalLineToRelative(10.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(7.0f);
        r12.curveTo(23.0f, 5.9f, 22.1f, 5.0f, 21.0f, 5.0f);
        r12.close();
        r12.moveTo(18.0f, 7.0f);
        r12.verticalLineToRelative(10.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(18.0f);
        r12.close();
        r12.moveTo(14.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(12.5f, 11.59f, 12.5f, 12.0f);
        r12.reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(14.0f, 12.41f, 14.0f, 12.0f);
        r12.close();
        r12.moveTo(9.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(7.5f, 11.59f, 7.5f, 12.0f);
        r12.reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(9.0f, 12.41f, 9.0f, 12.0f);
        r12.close();
        r12.moveTo(16.5f, 12.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(15.0f, 11.59f, 15.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(16.5f, 12.41f, 16.5f, 12.0f);
        r12.close();
        r12.moveTo(11.5f, 12.0f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(10.0f, 11.59f, 10.0f, 12.0f);
        r12.reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveTo(11.5f, 12.41f, 11.5f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _smartScreen = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
