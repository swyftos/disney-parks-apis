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

/* JADX INFO: compiled from: TransferWithinAStation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_transferWithinAStation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TransferWithinAStation", "Landroidx/compose/material/icons/Icons$Outlined;", "getTransferWithinAStation", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransferWithinAStationKt {
    private static ImageVector _transferWithinAStation;

    static {
    }

    public static final ImageVector getTransferWithinAStation(Icons.Outlined r19) {
        ImageVector r0 = _transferWithinAStation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TransferWithinAStation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.49f, 15.5f);
        r12.verticalLineToRelative(-1.75f);
        r12.lineTo(14.0f, 16.25f);
        r12.lineToRelative(2.49f, 2.5f);
        r12.lineTo(16.49f, 17.0f);
        r12.lineTo(22.0f, 17.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.horizontalLineToRelative(-5.51f);
        r12.close();
        r12.moveTo(19.51f, 19.75f);
        r12.lineTo(14.0f, 19.75f);
        r12.verticalLineToRelative(1.5f);
        r12.horizontalLineToRelative(5.51f);
        r12.lineTo(19.51f, 23.0f);
        r12.lineTo(22.0f, 20.5f);
        r12.lineTo(19.51f, 18.0f);
        r12.verticalLineToRelative(1.75f);
        r12.close();
        r12.moveTo(9.5f, 5.5f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.close();
        r12.moveTo(5.75f, 8.9f);
        r12.lineTo(3.0f, 23.0f);
        r12.horizontalLineToRelative(2.1f);
        r12.lineToRelative(1.75f, -8.0f);
        r12.lineTo(9.0f, 17.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-7.55f);
        r12.lineTo(8.95f, 13.4f);
        r12.lineToRelative(0.6f, -3.0f);
        r12.curveTo(10.85f, 12.0f, 12.8f, 13.0f, 15.0f, 13.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-1.85f, 0.0f, -3.45f, -1.0f, -4.35f, -2.45f);
        r12.lineToRelative(-0.95f, -1.6f);
        r12.curveTo(9.35f, 6.35f, 8.7f, 6.0f, 8.0f, 6.0f);
        r12.curveToRelative(-0.25f, 0.0f, -0.5f, 0.05f, -0.75f, 0.15f);
        r12.lineTo(2.0f, 8.3f);
        r12.lineTo(2.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(4.0f, 9.65f);
        r12.lineToRelative(1.75f, -0.75f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _transferWithinAStation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
