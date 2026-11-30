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

/* JADX INFO: compiled from: _21mp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__21mp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_21mp", "Landroidx/compose/material/icons/Icons$Outlined;", "get_21mp", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _21mpKt {
    private static ImageVector __21mp;

    static {
    }

    public static final ImageVector get_21mp(Icons.Outlined r19) {
        ImageVector r0 = __21mp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined._21mp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 3.0f);
        r12.horizontalLineTo(5.0f);
        r12.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(19.0f, 19.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.5f, 11.5f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.lineToRelative(0.0f, -6.0f);
        r2.lineToRelative(-3.0f, 0.0f);
        r2.lineToRelative(0.0f, 1.5f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r17 = new PathBuilder();
        r17.moveTo(12.0f, 10.0f);
        r17.horizontalLineTo(9.0f);
        r17.verticalLineTo(9.0f);
        r17.horizontalLineToRelative(2.0f);
        r17.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r17.verticalLineTo(6.5f);
        r17.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r17.horizontalLineTo(7.5f);
        r17.verticalLineTo(7.0f);
        r17.horizontalLineToRelative(3.0f);
        r17.verticalLineToRelative(1.0f);
        r17.horizontalLineToRelative(-2.0f);
        r17.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r17.verticalLineToRelative(2.5f);
        r17.horizontalLineTo(12.0f);
        r17.verticalLineTo(10.0f);
        r17.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r17.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(7.5f, 14.0f);
        r112.horizontalLineToRelative(1.0f);
        r112.verticalLineToRelative(3.0f);
        r112.horizontalLineTo(10.0f);
        r112.verticalLineToRelative(-3.0f);
        r112.horizontalLineToRelative(1.0f);
        r112.verticalLineToRelative(4.5f);
        r112.horizontalLineToRelative(1.5f);
        r112.verticalLineToRelative(-5.0f);
        r112.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r112.horizontalLineTo(7.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineToRelative(5.0f);
        r112.horizontalLineToRelative(1.5f);
        r112.verticalLineTo(14.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r20 = VectorKt.getDefaultFillType();
        Brush r21 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(15.0f, 17.0f);
        r115.horizontalLineToRelative(2.0f);
        r115.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r115.verticalLineToRelative(-2.5f);
        r115.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r115.horizontalLineToRelative(-3.5f);
        r115.verticalLineToRelative(6.0f);
        r115.horizontalLineTo(15.0f);
        r115.verticalLineTo(17.0f);
        r115.close();
        r115.moveTo(15.0f, 14.0f);
        r115.horizontalLineToRelative(1.5f);
        r115.verticalLineToRelative(1.5f);
        r115.horizontalLineTo(15.0f);
        r115.verticalLineTo(14.0f);
        r115.close();
        ImageVector r22 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r20, "", r21, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __21mp = r22;
        Intrinsics.checkNotNull(r22);
        return r22;
    }
}
