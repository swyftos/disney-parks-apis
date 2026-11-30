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

/* JADX INFO: compiled from: TransferWithinAStation.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_transferWithinAStation", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TransferWithinAStation", "Landroidx/compose/material/icons/Icons$Rounded;", "getTransferWithinAStation", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TransferWithinAStationKt {
    private static ImageVector _transferWithinAStation;

    static {
    }

    public static final ImageVector getTransferWithinAStation(Icons.Rounded r19) {
        ImageVector r0 = _transferWithinAStation;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.TransferWithinAStation", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(22.0f, 15.5f);
        r12.horizontalLineToRelative(-5.52f);
        r12.verticalLineToRelative(-0.77f);
        r12.curveToRelative(0.0f, -0.36f, -0.44f, -0.54f, -0.69f, -0.29f);
        r12.lineToRelative(-1.51f, 1.52f);
        r12.curveToRelative(-0.16f, 0.16f, -0.16f, 0.41f, 0.0f, 0.57f);
        r12.lineToRelative(1.51f, 1.52f);
        r12.curveToRelative(0.26f, 0.26f, 0.69f, 0.08f, 0.69f, -0.29f);
        r12.lineTo(16.48f, 17.0f);
        r12.lineTo(22.0f, 17.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.close();
        r12.moveTo(21.72f, 20.21f);
        r12.lineToRelative(-1.51f, -1.52f);
        r12.curveToRelative(-0.26f, -0.26f, -0.69f, -0.08f, -0.69f, 0.29f);
        r12.verticalLineToRelative(0.77f);
        r12.lineTo(14.0f, 19.75f);
        r12.verticalLineToRelative(1.5f);
        r12.horizontalLineToRelative(5.52f);
        r12.verticalLineToRelative(0.77f);
        r12.curveToRelative(0.0f, 0.36f, 0.44f, 0.54f, 0.69f, 0.29f);
        r12.lineToRelative(1.51f, -1.52f);
        r12.curveToRelative(0.16f, -0.16f, 0.16f, -0.42f, 0.0f, -0.58f);
        r12.close();
        r12.moveTo(9.5f, 5.5f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.close();
        r12.moveTo(5.75f, 8.9f);
        r12.lineTo(3.23f, 21.81f);
        r12.curveToRelative(-0.12f, 0.62f, 0.35f, 1.19f, 0.98f, 1.19f);
        r12.horizontalLineToRelative(0.09f);
        r12.curveToRelative(0.47f, 0.0f, 0.88f, -0.33f, 0.98f, -0.79f);
        r12.lineTo(6.85f, 15.0f);
        r12.lineTo(9.0f, 17.0f);
        r12.verticalLineToRelative(5.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-5.72f);
        r12.curveToRelative(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        r12.lineTo(8.95f, 13.4f);
        r12.lineToRelative(0.6f, -3.0f);
        r12.curveToRelative(1.07f, 1.32f, 2.58f, 2.23f, 4.31f, 2.51f);
        r12.curveToRelative(0.6f, 0.1f, 1.14f, -0.39f, 1.14f, -1.0f);
        r12.curveToRelative(0.0f, -0.49f, -0.36f, -0.9f, -0.84f, -0.98f);
        r12.curveToRelative(-1.49f, -0.25f, -2.75f, -1.15f, -3.51f, -2.38f);
        r12.lineToRelative(-0.95f, -1.6f);
        r12.curveTo(9.35f, 6.35f, 8.7f, 6.0f, 8.0f, 6.0f);
        r12.curveToRelative(-0.25f, 0.0f, -0.5f, 0.05f, -0.75f, 0.15f);
        r12.lineTo(3.24f, 7.79f);
        r12.curveTo(2.49f, 8.1f, 2.0f, 8.83f, 2.0f, 9.64f);
        r12.lineTo(2.0f, 12.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(4.0f, 9.65f);
        r12.lineToRelative(1.75f, -0.75f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _transferWithinAStation = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
