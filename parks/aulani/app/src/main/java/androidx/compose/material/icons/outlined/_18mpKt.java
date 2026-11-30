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

/* JADX INFO: compiled from: _18mp.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"__18mp", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_18mp", "Landroidx/compose/material/icons/Icons$Outlined;", "get_18mp", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class _18mpKt {
    private static ImageVector __18mp;

    static {
    }

    public static final ImageVector get_18mp(Icons.Outlined r19) {
        ImageVector r0 = __18mp;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined._18mp", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.5f, 14.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(4.5f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-5.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineTo(14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(13.5f, 18.5f);
        r15.horizontalLineTo(15.0f);
        r15.verticalLineTo(17.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(-2.5f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-3.5f);
        r15.verticalLineTo(18.5f);
        r15.close();
        r15.moveTo(15.0f, 14.0f);
        r15.horizontalLineToRelative(1.5f);
        r15.verticalLineToRelative(1.5f);
        r15.horizontalLineTo(15.0f);
        r15.verticalLineTo(14.0f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(19.0f, 3.0f);
        r18.horizontalLineTo(5.0f);
        r18.curveTo(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        r18.verticalLineToRelative(14.0f);
        r18.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r18.horizontalLineToRelative(14.0f);
        r18.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r18.verticalLineTo(5.0f);
        r18.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r18.close();
        r18.moveTo(19.0f, 19.0f);
        r18.horizontalLineTo(5.0f);
        r18.verticalLineTo(5.0f);
        r18.horizontalLineToRelative(14.0f);
        r18.verticalLineTo(19.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.5f, 11.5f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.lineToRelative(0.0f, -6.0f);
        r2.lineToRelative(-3.0f, 0.0f);
        r2.lineToRelative(0.0f, 1.5f);
        r2.lineToRelative(1.5f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r112 = StrokeCap.Companion.getButt-KaPHkGw();
        int r113 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r114 = new PathBuilder();
        r114.moveTo(13.0f, 11.5f);
        r114.horizontalLineToRelative(2.5f);
        r114.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r114.verticalLineToRelative(-4.0f);
        r114.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r114.horizontalLineTo(13.0f);
        r114.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r114.verticalLineToRelative(4.0f);
        r114.curveTo(12.0f, 11.05f, 12.45f, 11.5f, 13.0f, 11.5f);
        r114.close();
        r114.moveTo(13.5f, 6.5f);
        r114.horizontalLineTo(15.0f);
        r114.verticalLineTo(8.0f);
        r114.horizontalLineToRelative(-1.5f);
        r114.verticalLineTo(6.5f);
        r114.close();
        r114.moveTo(13.5f, 9.0f);
        r114.horizontalLineTo(15.0f);
        r114.verticalLineToRelative(1.5f);
        r114.horizontalLineToRelative(-1.5f);
        r114.verticalLineTo(9.0f);
        r114.close();
        ImageVector r23 = ImageVector.Builder.addPath-oIyEayM$default(r1, r114.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r112, r113, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        __18mp = r23;
        Intrinsics.checkNotNull(r23);
        return r23;
    }
}
