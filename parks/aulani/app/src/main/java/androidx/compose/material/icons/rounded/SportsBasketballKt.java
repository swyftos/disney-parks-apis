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

/* JADX INFO: compiled from: SportsBasketball.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sportsBasketball", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SportsBasketball", "Landroidx/compose/material/icons/Icons$Rounded;", "getSportsBasketball", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SportsBasketballKt {
    private static ImageVector _sportsBasketball;

    static {
    }

    public static final ImageVector getSportsBasketball(Icons.Rounded r19) {
        ImageVector r0 = _sportsBasketball;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SportsBasketball", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.09f, 11.0f);
        r12.horizontalLineToRelative(4.86f);
        r12.curveToRelative(-0.16f, -1.61f, -0.71f, -3.11f, -1.54f, -4.4f);
        r12.curveTo(18.68f, 7.43f, 17.42f, 9.05f, 17.09f, 11.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(6.91f, 11.0f);
        r15.curveTo(6.58f, 9.05f, 5.32f, 7.43f, 3.59f, 6.6f);
        r15.curveTo(2.76f, 7.89f, 2.21f, 9.39f, 2.05f, 11.0f);
        r15.horizontalLineTo(6.91f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(15.07f, 11.0f);
        r18.curveToRelative(0.32f, -2.59f, 1.88f, -4.79f, 4.06f, -6.0f);
        r18.curveToRelative(-1.6f, -1.63f, -3.74f, -2.71f, -6.13f, -2.95f);
        r18.verticalLineTo(11.0f);
        r18.horizontalLineTo(15.07f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(8.93f, 11.0f);
        r112.horizontalLineTo(11.0f);
        r112.verticalLineTo(2.05f);
        r112.curveTo(8.61f, 2.29f, 6.46f, 3.37f, 4.87f, 5.0f);
        r112.curveTo(7.05f, 6.21f, 8.61f, 8.41f, 8.93f, 11.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(15.07f, 13.0f);
        r115.horizontalLineTo(13.0f);
        r115.verticalLineToRelative(8.95f);
        r115.curveToRelative(2.39f, -0.24f, 4.54f, -1.32f, 6.13f, -2.95f);
        r115.curveTo(16.95f, 17.79f, 15.39f, 15.59f, 15.07f, 13.0f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(3.59f, 17.4f);
        r118.curveToRelative(1.72f, -0.83f, 2.99f, -2.46f, 3.32f, -4.4f);
        r118.horizontalLineTo(2.05f);
        r118.curveTo(2.21f, 14.61f, 2.76f, 16.11f, 3.59f, 17.4f);
        r118.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r25 = VectorKt.getDefaultFillType();
        Brush r26 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r119 = StrokeCap.Companion.getButt-KaPHkGw();
        int r120 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r121 = new PathBuilder();
        r121.moveTo(17.09f, 13.0f);
        r121.curveToRelative(0.33f, 1.95f, 1.59f, 3.57f, 3.32f, 4.4f);
        r121.curveToRelative(0.83f, -1.29f, 1.38f, -2.79f, 1.54f, -4.4f);
        r121.horizontalLineTo(17.09f);
        r121.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r121.getNodes(), r25, "", r26, 1.0f, null, 1.0f, 1.0f, r119, r120, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r27 = VectorKt.getDefaultFillType();
        Brush r28 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r122 = StrokeCap.Companion.getButt-KaPHkGw();
        int r123 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r124 = new PathBuilder();
        r124.moveTo(8.93f, 13.0f);
        r124.curveToRelative(-0.32f, 2.59f, -1.88f, 4.79f, -4.06f, 6.0f);
        r124.curveToRelative(1.6f, 1.63f, 3.74f, 2.71f, 6.13f, 2.95f);
        r124.verticalLineTo(13.0f);
        r124.horizontalLineTo(8.93f);
        r124.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r124.getNodes(), r27, "", r28, 1.0f, null, 1.0f, 1.0f, r122, r123, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sportsBasketball = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
