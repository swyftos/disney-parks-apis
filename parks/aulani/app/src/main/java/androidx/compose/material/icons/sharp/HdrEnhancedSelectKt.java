package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: HdrEnhancedSelect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrEnhancedSelect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrEnhancedSelect", "Landroidx/compose/material/icons/Icons$Sharp;", "getHdrEnhancedSelect", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrEnhancedSelectKt {
    private static ImageVector _hdrEnhancedSelect;

    static {
    }

    public static final ImageVector getHdrEnhancedSelect(Icons.Sharp r19) {
        ImageVector r0 = _hdrEnhancedSelect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.HdrEnhancedSelect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(8.69f, 2.0f, 6.0f, 4.69f, 6.0f, 8.0f);
        r12.reflectiveCurveToRelative(2.69f, 6.0f, 6.0f, 6.0f);
        r12.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r12.reflectiveCurveTo(15.31f, 2.0f, 12.0f, 2.0f);
        r12.close();
        r12.moveTo(15.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(10.0f, 16.0f);
        r15.horizontalLineTo(6.5f);
        r15.verticalLineToRelative(6.0f);
        r15.horizontalLineTo(10.0f);
        r15.curveToRelative(0.8f, 0.0f, 1.5f, -0.7f, 1.5f, -1.5f);
        r15.verticalLineToRelative(-3.0f);
        r15.curveTo(11.5f, 16.7f, 10.8f, 16.0f, 10.0f, 16.0f);
        r15.close();
        r15.moveTo(10.0f, 20.5f);
        r15.horizontalLineTo(8.0f);
        r15.verticalLineToRelative(-3.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(20.5f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(18.0f, 16.0f);
        r2.horizontalLineToRelative(-5.0f);
        r2.verticalLineToRelative(6.0f);
        r2.horizontalLineToRelative(1.5f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(1.1f);
        r2.lineToRelative(0.9f, 2.0f);
        r2.horizontalLineTo(18.0f);
        r2.lineToRelative(-0.86f, -2.0f);
        r2.horizontalLineTo(18.0f);
        r2.verticalLineTo(16.0f);
        r2.close();
        r2.moveTo(16.5f, 18.5f);
        r2.horizontalLineToRelative(-2.0f);
        r2.verticalLineToRelative(-1.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineTo(18.5f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r20 = new PathBuilder();
        r20.moveTo(3.5f, 18.0f);
        r20.lineToRelative(-2.0f, 0.0f);
        r20.lineToRelative(0.0f, -2.0f);
        r20.lineToRelative(-1.5f, 0.0f);
        r20.lineToRelative(0.0f, 6.0f);
        r20.lineToRelative(1.5f, 0.0f);
        r20.lineToRelative(0.0f, -2.5f);
        r20.lineToRelative(2.0f, 0.0f);
        r20.lineToRelative(0.0f, 2.5f);
        r20.lineToRelative(1.5f, 0.0f);
        r20.lineToRelative(0.0f, -6.0f);
        r20.lineToRelative(-1.5f, 0.0f);
        r20.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r20.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r23 = new PathBuilder();
        r23.moveTo(22.0f, 18.5f);
        r23.lineToRelative(0.0f, -2.0f);
        r23.lineToRelative(-1.5f, 0.0f);
        r23.lineToRelative(0.0f, 2.0f);
        r23.lineToRelative(-2.0f, 0.0f);
        r23.lineToRelative(0.0f, 1.5f);
        r23.lineToRelative(2.0f, 0.0f);
        r23.lineToRelative(0.0f, 2.0f);
        r23.lineToRelative(1.5f, 0.0f);
        r23.lineToRelative(0.0f, -2.0f);
        r23.lineToRelative(2.0f, 0.0f);
        r23.lineToRelative(0.0f, -1.5f);
        r23.close();
        ImageVector r24 = ImageVector.Builder.addPath-oIyEayM$default(r1, r23.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrEnhancedSelect = r24;
        Intrinsics.checkNotNull(r24);
        return r24;
    }
}
