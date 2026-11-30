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

/* JADX INFO: compiled from: BusAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_busAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BusAlert", "Landroidx/compose/material/icons/Icons$Filled;", "getBusAlert", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BusAlertKt {
    private static ImageVector _busAlert;

    static {
    }

    public static final ImageVector getBusAlert(Icons.Filled r20) {
        ImageVector r0 = _busAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.BusAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 1.0f);
        r12.arcToRelative(7.0f, 7.0f, 0.0f, false, false, -5.78f, 3.05f);
        r12.lineToRelative(0.02f, -0.03f);
        r12.curveTo(9.84f, 4.0f, 9.42f, 4.0f, 9.0f, 4.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 0.5f, -8.0f, 4.0f);
        r12.verticalLineToRelative(10.0f);
        r12.curveToRelative(0.0f, 0.88f, 0.39f, 1.67f, 1.0f, 2.22f);
        r12.lineTo(2.0f, 22.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.78f);
        r12.curveToRelative(0.61f, -0.55f, 1.0f, -1.34f, 1.0f, -2.22f);
        r12.verticalLineToRelative(-3.08f);
        r12.arcTo(7.0f, 7.0f, 0.0f, false, false, 16.0f, 1.0f);
        r12.close();
        r12.moveTo(4.5f, 19.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 0.0f, -3.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, false, true, 0.0f, 3.0f);
        r12.close();
        r12.moveTo(3.0f, 13.0f);
        r12.lineTo(3.0f, 8.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 1.96f, 0.81f, 3.73f, 2.11f, 5.0f);
        r12.lineTo(3.0f, 13.0f);
        r12.close();
        r12.moveTo(13.5f, 19.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 0.0f, -3.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, false, true, 0.0f, 3.0f);
        r12.close();
        r12.moveTo(16.0f, 13.0f);
        r12.arcToRelative(5.0f, 5.0f, 0.0f, true, true, 0.0f, -10.0f);
        r12.arcToRelative(5.0f, 5.0f, 0.0f, false, true, 0.0f, 10.0f);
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
        _busAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
