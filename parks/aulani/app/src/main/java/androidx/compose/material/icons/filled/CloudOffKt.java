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

/* JADX INFO: compiled from: CloudOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cloudOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CloudOff", "Landroidx/compose/material/icons/Icons$Filled;", "getCloudOff", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CloudOffKt {
    private static ImageVector _cloudOff;

    static {
    }

    public static final ImageVector getCloudOff(Icons.Filled r19) {
        ImageVector r0 = _cloudOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.CloudOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.35f, 10.04f);
        r12.curveTo(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(-1.48f, 0.0f, -2.85f, 0.43f, -4.01f, 1.17f);
        r12.lineToRelative(1.46f, 1.46f);
        r12.curveTo(10.21f, 6.23f, 11.08f, 6.0f, 12.0f, 6.0f);
        r12.curveToRelative(3.04f, 0.0f, 5.5f, 2.46f, 5.5f, 5.5f);
        r12.verticalLineToRelative(0.5f);
        r12.horizontalLineTo(19.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        r12.curveToRelative(0.0f, 1.13f, -0.64f, 2.11f, -1.56f, 2.62f);
        r12.lineToRelative(1.45f, 1.45f);
        r12.curveTo(23.16f, 18.16f, 24.0f, 16.68f, 24.0f, 15.0f);
        r12.curveToRelative(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        r12.close();
        r12.moveTo(3.0f, 5.27f);
        r12.lineToRelative(2.75f, 2.74f);
        r12.curveTo(2.56f, 8.15f, 0.0f, 10.77f, 0.0f, 14.0f);
        r12.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r12.horizontalLineToRelative(11.73f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.lineTo(21.0f, 20.73f);
        r12.lineTo(4.27f, 4.0f);
        r12.lineTo(3.0f, 5.27f);
        r12.close();
        r12.moveTo(7.73f, 10.0f);
        r12.lineToRelative(8.0f, 8.0f);
        r12.horizontalLineTo(6.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        r12.reflectiveCurveToRelative(1.79f, -4.0f, 4.0f, -4.0f);
        r12.horizontalLineToRelative(1.73f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cloudOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
