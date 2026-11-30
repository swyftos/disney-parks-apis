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

/* JADX INFO: compiled from: RailwayAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_railwayAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RailwayAlert", "Landroidx/compose/material/icons/Icons$Filled;", "getRailwayAlert", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RailwayAlertKt {
    private static ImageVector _railwayAlert;

    static {
    }

    public static final ImageVector getRailwayAlert(Icons.Filled r20) {
        ImageVector r0 = _railwayAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.RailwayAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 8.0f);
        r12.arcToRelative(7.0f, 7.0f, 0.0f, false, false, -11.95f, -4.95f);
        r12.arcTo(33.8f, 33.8f, 0.0f, false, false, 9.0f, 3.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 0.5f, -8.0f, 4.0f);
        r12.verticalLineToRelative(10.5f);
        r12.arcTo(3.5f, 3.5f, 0.0f, false, false, 4.5f, 21.0f);
        r12.lineTo(3.0f, 22.5f);
        r12.verticalLineToRelative(0.5f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.lineTo(13.5f, 21.0f);
        r12.arcToRelative(3.5f, 3.5f, 0.0f, false, false, 3.5f, -3.5f);
        r12.verticalLineToRelative(-2.58f);
        r12.arcTo(7.0f, 7.0f, 0.0f, false, false, 23.0f, 8.0f);
        r12.close();
        r12.moveTo(3.0f, 12.0f);
        r12.lineTo(3.0f, 7.0f);
        r12.horizontalLineToRelative(6.08f);
        r12.arcToRelative(6.96f, 6.96f, 0.0f, false, false, 1.18f, 5.0f);
        r12.lineTo(3.0f, 12.0f);
        r12.close();
        r12.moveTo(9.0f, 19.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.close();
        r12.moveTo(16.71f, 12.94f);
        r12.lineToRelative(-0.2f, 0.03f);
        r12.lineTo(16.0f, 13.0f);
        r12.lineToRelative(-0.47f, -0.02f);
        r12.lineToRelative(-0.16f, -0.02f);
        r12.lineToRelative(-0.29f, -0.04f);
        r12.lineToRelative(-0.2f, -0.04f);
        r12.lineToRelative(-0.22f, -0.06f);
        r12.arcToRelative(1.55f, 1.55f, 0.0f, false, true, -0.23f, -0.07f);
        r12.lineToRelative(-0.13f, -0.05f);
        r12.arcTo(4.99f, 4.99f, 0.0f, false, true, 11.1f, 7.0f);
        r12.curveToRelative(0.04f, -0.19f, 0.09f, -0.37f, 0.15f, -0.54f);
        r12.lineToRelative(0.05f, -0.14f);
        r12.lineToRelative(0.15f, -0.38f);
        r12.lineToRelative(0.07f, -0.15f);
        r12.lineToRelative(0.2f, -0.36f);
        r12.lineToRelative(0.07f, -0.12f);
        r12.lineToRelative(0.3f, -0.42f);
        r12.lineToRelative(0.02f, -0.02f);
        r12.curveToRelative(0.24f, -0.3f, 0.52f, -0.57f, 0.82f, -0.81f);
        r12.lineToRelative(0.01f, -0.01f);
        r12.lineToRelative(0.46f, -0.32f);
        r12.lineToRelative(0.03f, -0.02f);
        r12.arcTo(5.25f, 5.25f, 0.0f, false, true, 16.0f, 3.0f);
        r12.arcToRelative(5.0f, 5.0f, 0.0f, false, true, 0.71f, 9.94f);
        r12.close();
        r12.moveTo(15.0f, 4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(15.0f, 10.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _railwayAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
