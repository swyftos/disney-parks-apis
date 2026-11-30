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

/* JADX INFO: compiled from: TheaterComedy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_theaterComedy", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TheaterComedy", "Landroidx/compose/material/icons/Icons$Outlined;", "getTheaterComedy", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TheaterComedyKt {
    private static ImageVector _theaterComedy;

    static {
    }

    public static final ImageVector getTheaterComedy(Icons.Outlined r20) {
        ImageVector r0 = _theaterComedy;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.TheaterComedy", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.0f, 6.5f);
        r12.moveToRelative(-1.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 6.5f);
        r15.moveToRelative(-1.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(16.99f, 9.0f);
        r18.curveToRelative(-1.38f, 0.0f, -2.5f, 0.84f, -2.5f, 1.88f);
        r18.horizontalLineToRelative(5.0f);
        r18.curveTo(19.49f, 9.84f, 18.37f, 9.0f, 16.99f, 9.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(1.0f, 16.0f);
        r112.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r112.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r112.verticalLineTo(9.0f);
        r112.horizontalLineTo(1.0f);
        r112.verticalLineTo(16.0f);
        r112.close();
        r112.moveTo(3.0f, 11.0f);
        r112.horizontalLineToRelative(8.0f);
        r112.verticalLineToRelative(5.0f);
        r112.curveToRelative(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        r112.reflectiveCurveToRelative(-4.0f, -1.79f, -4.0f, -4.0f);
        r112.verticalLineTo(11.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(11.0f, 2.0f);
        r115.verticalLineToRelative(5.5f);
        r115.horizontalLineToRelative(2.0f);
        r115.verticalLineTo(4.0f);
        r115.horizontalLineToRelative(8.0f);
        r115.verticalLineToRelative(5.0f);
        r115.curveToRelative(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        r115.curveToRelative(-0.95f, 0.0f, -1.81f, -0.35f, -2.5f, -0.9f);
        r115.verticalLineToRelative(2.35f);
        r115.curveTo(15.26f, 14.8f, 16.11f, 15.0f, 17.0f, 15.0f);
        r115.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r115.verticalLineTo(2.0f);
        r115.horizontalLineTo(11.0f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(5.0f, 13.5f);
        r118.moveToRelative(-1.0f, 0.0f);
        r118.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r118.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r25 = VectorKt.getDefaultFillType();
        Brush r26 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r119 = StrokeCap.Companion.getButt-KaPHkGw();
        int r120 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r121 = new PathBuilder();
        r121.moveTo(9.0f, 13.5f);
        r121.moveToRelative(-1.0f, 0.0f);
        r121.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r121.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r121.getNodes(), r25, "", r26, 1.0f, null, 1.0f, 1.0f, r119, r120, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r27 = VectorKt.getDefaultFillType();
        Brush r28 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r122 = StrokeCap.Companion.getButt-KaPHkGw();
        int r123 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r124 = new PathBuilder();
        r124.moveTo(7.0f, 17.88f);
        r124.curveToRelative(1.38f, 0.0f, 2.5f, -0.84f, 2.5f, -1.88f);
        r124.horizontalLineToRelative(-5.0f);
        r124.curveTo(4.5f, 17.04f, 5.62f, 17.88f, 7.0f, 17.88f);
        r124.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r124.getNodes(), r27, "", r28, 1.0f, null, 1.0f, 1.0f, r122, r123, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _theaterComedy = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
