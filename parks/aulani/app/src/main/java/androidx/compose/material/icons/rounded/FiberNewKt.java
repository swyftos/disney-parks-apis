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

/* JADX INFO: compiled from: FiberNew.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fiberNew", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FiberNew", "Landroidx/compose/material/icons/Icons$Rounded;", "getFiberNew", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FiberNewKt {
    private static ImageVector _fiberNew;

    static {
    }

    public static final ImageVector getFiberNew(Icons.Rounded r19) {
        ImageVector r0 = _fiberNew;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FiberNew", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 4.0f);
        r12.lineTo(4.0f, 4.0f);
        r12.curveToRelative(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
        r12.lineTo(2.0f, 18.0f);
        r12.curveToRelative(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        r12.lineTo(22.0f, 6.0f);
        r12.curveToRelative(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
        r12.close();
        r12.moveTo(8.5f, 14.21f);
        r12.curveToRelative(0.0f, 0.43f, -0.36f, 0.79f, -0.79f, 0.79f);
        r12.curveToRelative(-0.25f, 0.0f, -0.49f, -0.12f, -0.64f, -0.33f);
        r12.lineTo(4.75f, 11.5f);
        r12.verticalLineToRelative(2.88f);
        r12.curveToRelative(0.0f, 0.35f, -0.28f, 0.62f, -0.62f, 0.62f);
        r12.reflectiveCurveToRelative(-0.63f, -0.28f, -0.63f, -0.62f);
        r12.lineTo(3.5f, 9.79f);
        r12.curveToRelative(0.0f, -0.43f, 0.36f, -0.79f, 0.79f, -0.79f);
        r12.horizontalLineToRelative(0.05f);
        r12.curveToRelative(0.26f, 0.0f, 0.5f, 0.12f, 0.65f, 0.33f);
        r12.lineToRelative(2.26f, 3.17f);
        r12.lineTo(7.25f, 9.62f);
        r12.curveToRelative(0.0f, -0.34f, 0.28f, -0.62f, 0.63f, -0.62f);
        r12.reflectiveCurveToRelative(0.62f, 0.28f, 0.62f, 0.62f);
        r12.verticalLineToRelative(4.59f);
        r12.close();
        r12.moveTo(13.5f, 9.64f);
        r12.curveToRelative(0.0f, 0.35f, -0.28f, 0.62f, -0.62f, 0.62f);
        r12.lineTo(11.0f, 10.26f);
        r12.verticalLineToRelative(1.12f);
        r12.horizontalLineToRelative(1.88f);
        r12.curveToRelative(0.35f, 0.0f, 0.62f, 0.28f, 0.62f, 0.62f);
        r12.verticalLineToRelative(0.01f);
        r12.curveToRelative(0.0f, 0.35f, -0.28f, 0.62f, -0.62f, 0.62f);
        r12.lineTo(11.0f, 12.63f);
        r12.verticalLineToRelative(1.11f);
        r12.horizontalLineToRelative(1.88f);
        r12.curveToRelative(0.35f, 0.0f, 0.62f, 0.28f, 0.62f, 0.62f);
        r12.curveToRelative(0.0f, 0.35f, -0.28f, 0.62f, -0.62f, 0.62f);
        r12.horizontalLineToRelative(-2.53f);
        r12.curveToRelative(-0.47f, 0.0f, -0.85f, -0.38f, -0.85f, -0.85f);
        r12.verticalLineToRelative(-4.3f);
        r12.curveToRelative(0.0f, -0.45f, 0.38f, -0.83f, 0.85f, -0.83f);
        r12.horizontalLineToRelative(2.53f);
        r12.curveToRelative(0.35f, 0.0f, 0.62f, 0.28f, 0.62f, 0.62f);
        r12.verticalLineToRelative(0.02f);
        r12.close();
        r12.moveTo(20.5f, 14.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.lineTo(14.5f, 9.62f);
        r12.curveToRelative(0.0f, -0.34f, 0.28f, -0.62f, 0.62f, -0.62f);
        r12.reflectiveCurveToRelative(0.62f, 0.28f, 0.62f, 0.62f);
        r12.verticalLineToRelative(3.89f);
        r12.horizontalLineToRelative(1.13f);
        r12.verticalLineToRelative(-2.9f);
        r12.curveToRelative(0.0f, -0.35f, 0.28f, -0.62f, 0.62f, -0.62f);
        r12.reflectiveCurveToRelative(0.62f, 0.28f, 0.62f, 0.62f);
        r12.verticalLineToRelative(2.89f);
        r12.horizontalLineToRelative(1.12f);
        r12.lineTo(19.23f, 9.62f);
        r12.curveToRelative(0.0f, -0.35f, 0.28f, -0.62f, 0.62f, -0.62f);
        r12.reflectiveCurveToRelative(0.62f, 0.28f, 0.62f, 0.62f);
        r12.lineTo(20.47f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fiberNew = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
