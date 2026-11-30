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

/* JADX INFO: compiled from: HlsOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hlsOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HlsOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getHlsOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HlsOffKt {
    private static ImageVector _hlsOff;

    static {
    }

    public static final ImageVector getHlsOff(Icons.Rounded r19) {
        ImageVector r0 = _hlsOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HlsOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.83f, 15.0f);
        r12.horizontalLineToRelative(1.67f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.5f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.lineToRelative(2.04f, 0.0f);
        r12.curveToRelative(0.1f, 0.29f, 0.38f, 0.5f, 0.71f, 0.5f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(10.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-3.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.5f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.04f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(-0.1f, -0.29f, -0.38f, -0.5f, -0.71f, -0.5f);
        r12.curveToRelative(-0.12f, 0.0f, -0.24f, 0.03f, -0.34f, 0.08f);
        r12.lineTo(17.83f, 15.0f);
        r12.close();
        r12.moveTo(19.07f, 21.9f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.reflectiveCurveToRelative(0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(3.51f, 3.51f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.reflectiveCurveToRelative(-0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(4.48f, 4.48f);
        r12.curveTo(6.53f, 9.51f, 6.5f, 9.63f, 6.5f, 9.75f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(9.75f);
        r12.curveTo(4.5f, 9.34f, 4.16f, 9.0f, 3.75f, 9.0f);
        r12.reflectiveCurveTo(3.0f, 9.34f, 3.0f, 9.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveTo(3.0f, 14.66f, 3.34f, 15.0f, 3.75f, 15.0f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(12.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.75f);
        r12.curveTo(6.5f, 14.66f, 6.84f, 15.0f, 7.25f, 15.0f);
        r12.reflectiveCurveTo(8.0f, 14.66f, 8.0f, 14.25f);
        r12.verticalLineToRelative(-3.42f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(14.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.17f);
        r12.lineTo(19.07f, 21.9f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hlsOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
