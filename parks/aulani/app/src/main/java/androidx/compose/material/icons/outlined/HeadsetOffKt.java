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

/* JADX INFO: compiled from: HeadsetOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_headsetOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HeadsetOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getHeadsetOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HeadsetOffKt {
    private static ImageVector _headsetOff;

    static {
    }

    public static final ImageVector getHeadsetOff(Icons.Outlined r19) {
        ImageVector r0 = _headsetOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.HeadsetOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(3.87f, 0.0f, 7.0f, 3.13f, 7.0f, 7.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(0.17f);
        r12.lineTo(16.83f, 14.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineToRelative(2.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        r12.curveTo(9.98f, 2.0f, 8.12f, 2.67f, 6.62f, 3.8f);
        r12.lineToRelative(1.43f, 1.43f);
        r12.curveTo(9.17f, 4.45f, 10.53f, 4.0f, 12.0f, 4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(2.1f, 2.1f);
        r15.lineTo(0.69f, 3.51f);
        r15.lineToRelative(3.33f, 3.33f);
        r15.curveTo(3.37f, 8.09f, 3.0f, 9.5f, 3.0f, 11.0f);
        r15.verticalLineToRelative(7.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(4.0f);
        r15.verticalLineToRelative(-8.0f);
        r15.horizontalLineTo(5.0f);
        r15.verticalLineToRelative(-1.0f);
        r15.curveToRelative(0.0f, -0.94f, 0.19f, -1.83f, 0.52f, -2.65f);
        r15.lineTo(15.0f, 17.83f);
        r15.verticalLineTo(20.0f);
        r15.horizontalLineToRelative(2.17f);
        r15.lineToRelative(1.0f, 1.0f);
        r15.horizontalLineTo(12.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(7.0f);
        r15.curveToRelative(0.34f, 0.0f, 0.65f, -0.09f, 0.93f, -0.24f);
        r15.lineToRelative(0.55f, 0.55f);
        r15.lineToRelative(1.41f, -1.41f);
        r15.lineTo(2.1f, 2.1f);
        r15.close();
        r15.moveTo(7.0f, 14.0f);
        r15.verticalLineToRelative(4.0f);
        r15.horizontalLineTo(5.0f);
        r15.verticalLineToRelative(-4.0f);
        r15.horizontalLineTo(7.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _headsetOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
