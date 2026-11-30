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

/* JADX INFO: compiled from: MicExternalOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_micExternalOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MicExternalOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getMicExternalOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MicExternalOffKt {
    private static ImageVector _micExternalOff;

    static {
    }

    public static final ImageVector getMicExternalOff(Icons.Outlined r19) {
        ImageVector r0 = _micExternalOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MicExternalOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        r12.curveTo(6.38f, 2.0f, 5.81f, 2.19f, 5.33f, 2.5f);
        r12.lineToRelative(4.15f, 4.15f);
        r12.curveTo(9.8f, 6.18f, 10.0f, 5.61f, 10.0f, 5.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(14.0f, 6.0f);
        r15.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r15.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r15.verticalLineToRelative(9.17f);
        r15.lineToRelative(2.0f, 2.0f);
        r15.verticalLineTo(6.0f);
        r15.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r15.reflectiveCurveToRelative(-4.0f, 1.79f, -4.0f, 4.0f);
        r15.verticalLineToRelative(3.17f);
        r15.lineToRelative(2.0f, 2.0f);
        r15.verticalLineTo(6.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(2.1f, 2.1f);
        r18.lineTo(0.69f, 3.51f);
        r18.lineTo(5.17f, 8.0f);
        r18.horizontalLineTo(4.0f);
        r18.lineToRelative(1.0f, 10.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r18.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r18.verticalLineToRelative(-1.17f);
        r18.lineToRelative(6.49f, 6.49f);
        r18.lineToRelative(1.41f, -1.41f);
        r18.lineTo(2.1f, 2.1f);
        r18.close();
        r18.moveTo(7.19f, 16.0f);
        r18.horizontalLineTo(6.81f);
        r18.lineToRelative(-0.6f, -6.0f);
        r18.horizontalLineToRelative(0.96f);
        r18.lineToRelative(0.56f, 0.56f);
        r18.lineTo(7.19f, 16.0f);
        r18.close();
        r18.moveTo(12.0f, 18.0f);
        r18.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r18.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.lineToRelative(0.56f, -5.61f);
        r18.lineTo(12.0f, 14.83f);
        r18.verticalLineTo(18.0f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _micExternalOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
