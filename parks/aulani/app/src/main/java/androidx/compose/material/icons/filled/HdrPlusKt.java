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

/* JADX INFO: compiled from: HdrPlus.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrPlus", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrPlus", "Landroidx/compose/material/icons/Icons$Filled;", "getHdrPlus", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrPlusKt {
    private static ImageVector _hdrPlus;

    static {
    }

    public static final ImageVector getHdrPlus(Icons.Filled r19) {
        ImageVector r0 = _hdrPlus;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.HdrPlus", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.5f, 14.5f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(1.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(14.5f, 7.5f);
        r7.horizontalLineToRelative(1.5f);
        r7.verticalLineToRelative(3.0f);
        r7.horizontalLineToRelative(-1.5f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(12.0f, 2.0f);
        r16.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r16.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r16.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r16.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r16.close();
        r16.moveTo(12.0f, 15.5f);
        r16.curveToRelative(0.0f, 0.6f, -0.4f, 1.1f, -0.9f, 1.4f);
        r16.lineTo(12.0f, 19.0f);
        r16.horizontalLineToRelative(-1.5f);
        r16.lineToRelative(-0.9f, -2.0f);
        r16.horizontalLineTo(8.5f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineTo(7.0f);
        r16.verticalLineToRelative(-6.0f);
        r16.horizontalLineToRelative(3.5f);
        r16.curveToRelative(0.8f, 0.0f, 1.5f, 0.7f, 1.5f, 1.5f);
        r16.verticalLineTo(15.5f);
        r16.close();
        r16.moveTo(12.0f, 12.0f);
        r16.horizontalLineToRelative(-1.5f);
        r16.verticalLineTo(9.5f);
        r16.horizontalLineToRelative(-2.0f);
        r16.verticalLineTo(12.0f);
        r16.horizontalLineTo(7.0f);
        r16.verticalLineTo(6.0f);
        r16.horizontalLineToRelative(1.5f);
        r16.verticalLineToRelative(2.0f);
        r16.horizontalLineToRelative(2.0f);
        r16.verticalLineTo(6.0f);
        r16.horizontalLineTo(12.0f);
        r16.verticalLineTo(12.0f);
        r16.close();
        r16.moveTo(17.5f, 16.0f);
        r16.horizontalLineTo(16.0f);
        r16.verticalLineToRelative(1.5f);
        r16.horizontalLineToRelative(-1.5f);
        r16.verticalLineTo(16.0f);
        r16.horizontalLineTo(13.0f);
        r16.verticalLineToRelative(-1.5f);
        r16.horizontalLineToRelative(1.5f);
        r16.verticalLineTo(13.0f);
        r16.horizontalLineTo(16.0f);
        r16.verticalLineToRelative(1.49f);
        r16.horizontalLineToRelative(1.5f);
        r16.verticalLineTo(16.0f);
        r16.close();
        r16.moveTo(17.5f, 10.5f);
        r16.curveToRelative(0.0f, 0.8f, -0.7f, 1.5f, -1.5f, 1.5f);
        r16.horizontalLineToRelative(-3.0f);
        r16.verticalLineTo(6.0f);
        r16.horizontalLineToRelative(3.0f);
        r16.curveToRelative(0.8f, 0.0f, 1.5f, 0.7f, 1.5f, 1.5f);
        r16.verticalLineTo(10.5f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrPlus = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
