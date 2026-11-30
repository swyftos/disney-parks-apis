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

/* JADX INFO: compiled from: TaxiAlert.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_taxiAlert", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TaxiAlert", "Landroidx/compose/material/icons/Icons$Filled;", "getTaxiAlert", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TaxiAlertKt {
    private static ImageVector _taxiAlert;

    static {
    }

    public static final ImageVector getTaxiAlert(Icons.Filled r20) {
        ImageVector r0 = _taxiAlert;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.TaxiAlert", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 8.0f);
        r12.arcTo(7.0f, 7.0f, 0.0f, false, false, 9.68f, 5.0f);
        r12.lineTo(7.0f, 5.0f);
        r12.verticalLineToRelative(2.0f);
        r12.lineTo(4.5f, 7.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, false, false, -1.42f, 1.01f);
        r12.lineTo(1.0f, 14.0f);
        r12.verticalLineToRelative(8.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.verticalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, false, false, 1.0f, -1.0f);
        r12.verticalLineToRelative(-7.68f);
        r12.arcTo(7.01f, 7.01f, 0.0f, false, false, 23.0f, 8.0f);
        r12.close();
        r12.moveTo(4.5f, 8.5f);
        r12.horizontalLineToRelative(4.53f);
        r12.arcToRelative(6.93f, 6.93f, 0.0f, false, false, 2.08f, 4.5f);
        r12.lineTo(3.0f, 13.0f);
        r12.lineToRelative(1.5f, -4.5f);
        r12.close();
        r12.moveTo(4.5f, 18.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 0.0f, -3.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, false, true, 0.0f, 3.0f);
        r12.close();
        r12.moveTo(15.5f, 18.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 0.0f, -3.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, false, true, 0.0f, 3.0f);
        r12.close();
        r12.moveTo(18.43f, 12.37f);
        r12.lineToRelative(-0.21f, 0.11f);
        r12.lineToRelative(-0.18f, 0.09f);
        r12.arcToRelative(4.97f, 4.97f, 0.0f, false, true, -0.42f, 0.16f);
        r12.lineToRelative(-0.22f, 0.07f);
        r12.lineToRelative(-0.23f, 0.06f);
        r12.lineToRelative(-0.2f, 0.05f);
        r12.arcToRelative(5.0f, 5.0f, 0.0f, false, true, -5.94f, -4.41f);
        r12.arcTo(4.07f, 4.07f, 0.0f, false, true, 11.0f, 8.0f);
        r12.lineToRelative(0.02f, -0.47f);
        r12.lineToRelative(0.02f, -0.17f);
        r12.lineToRelative(0.04f, -0.28f);
        r12.lineToRelative(0.04f, -0.21f);
        r12.lineToRelative(0.05f, -0.21f);
        r12.lineToRelative(0.07f, -0.24f);
        r12.lineToRelative(0.05f, -0.13f);
        r12.arcToRelative(4.99f, 4.99f, 0.0f, false, true, 9.69f, 1.7f);
        r12.arcToRelative(4.96f, 4.96f, 0.0f, false, true, -2.55f, 4.38f);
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
        _taxiAlert = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
