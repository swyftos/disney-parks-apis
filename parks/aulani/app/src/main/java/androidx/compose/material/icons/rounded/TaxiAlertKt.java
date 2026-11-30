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

/* JADX INFO: compiled from: TaxiAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_taxiAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TaxiAlert", "Landroidx/compose/material/icons/Icons$Rounded;", "getTaxiAlert", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TaxiAlertKt {
    private static ImageVector _taxiAlert;

    static {
    }

    public static final ImageVector getTaxiAlert(Icons.Rounded r19) {
        ImageVector r0 = _taxiAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.TaxiAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 13.0f);
        r12.curveToRelative(-1.91f, 0.0f, -3.63f, -0.76f, -4.89f, -2.0f);
        r12.horizontalLineTo(4.81f);
        r12.lineToRelative(1.04f, -3.0f);
        r12.horizontalLineToRelative(5.44f);
        r12.curveTo(11.1f, 7.37f, 11.0f, 6.7f, 11.0f, 6.0f);
        r12.reflectiveCurveToRelative(0.1f, -1.37f, 0.29f, -2.0f);
        r12.horizontalLineTo(9.0f);
        r12.curveTo(8.45f, 4.0f, 8.0f, 4.45f, 8.0f, 5.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(5.5f);
        r12.curveTo(4.84f, 6.0f, 4.29f, 6.42f, 4.08f, 7.01f);
        r12.lineTo(2.0f, 13.0f);
        r12.verticalLineToRelative(7.5f);
        r12.curveTo(2.0f, 21.32f, 2.67f, 22.0f, 3.5f, 22.0f);
        r12.reflectiveCurveTo(5.0f, 21.32f, 5.0f, 20.5f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(0.5f);
        r12.curveToRelative(0.0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f);
        r12.reflectiveCurveToRelative(1.5f, -0.68f, 1.5f, -1.5f);
        r12.verticalLineTo(13.0f);
        r12.lineToRelative(-0.09f, -0.27f);
        r12.curveTo(19.3f, 12.9f, 18.66f, 13.0f, 18.0f, 13.0f);
        r12.close();
        r12.moveTo(6.5f, 17.0f);
        r12.curveTo(5.67f, 17.0f, 5.0f, 16.33f, 5.0f, 15.5f);
        r12.reflectiveCurveTo(5.67f, 14.0f, 6.5f, 14.0f);
        r12.reflectiveCurveTo(8.0f, 14.67f, 8.0f, 15.5f);
        r12.reflectiveCurveTo(7.33f, 17.0f, 6.5f, 17.0f);
        r12.close();
        r12.moveTo(15.5f, 17.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(16.33f, 17.0f, 15.5f, 17.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.0f, 1.0f);
        r15.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r15.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r15.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r15.reflectiveCurveTo(20.76f, 1.0f, 18.0f, 1.0f);
        r15.close();
        r15.moveTo(18.0f, 9.0f);
        r15.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r15.reflectiveCurveTo(17.72f, 8.0f, 18.0f, 8.0f);
        r15.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r15.reflectiveCurveTo(18.28f, 9.0f, 18.0f, 9.0f);
        r15.close();
        r15.moveTo(18.5f, 6.5f);
        r15.curveTo(18.5f, 6.78f, 18.28f, 7.0f, 18.0f, 7.0f);
        r15.reflectiveCurveToRelative(-0.5f, -0.22f, -0.5f, -0.5f);
        r15.verticalLineToRelative(-3.0f);
        r15.curveTo(17.5f, 3.22f, 17.72f, 3.0f, 18.0f, 3.0f);
        r15.reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f);
        r15.verticalLineTo(6.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _taxiAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
