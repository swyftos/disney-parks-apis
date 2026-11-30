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

/* JADX INFO: compiled from: Tungsten.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tungsten", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tungsten", "Landroidx/compose/material/icons/Icons$Rounded;", "getTungsten", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TungstenKt {
    private static ImageVector _tungsten;

    static {
    }

    public static final ImageVector getTungsten(Icons.Rounded r19) {
        ImageVector r0 = _tungsten;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Tungsten", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 19.0f);
        r12.lineTo(12.0f, 19.0f);
        r12.curveToRelative(-0.56f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineTo(21.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineTo(12.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(20.0f);
        r12.curveTo(13.0f, 19.45f, 12.55f, 19.0f, 12.0f, 19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(5.99f, 17.09f);
        r15.lineTo(5.28f, 17.8f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(0.71f, -0.71f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.curveTo(7.02f, 16.71f, 6.38f, 16.71f, 5.99f, 17.09f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(5.0f, 12.0f);
        r18.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r18.horizontalLineTo(3.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.verticalLineTo(12.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineTo(4.0f);
        r18.curveTo(4.55f, 13.0f, 5.0f, 12.55f, 5.0f, 12.0f);
        r18.lineTo(5.0f, 12.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(21.0f, 11.0f);
        r112.horizontalLineTo(20.0f);
        r112.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r112.verticalLineTo(12.0f);
        r112.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r112.horizontalLineTo(21.0f);
        r112.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r112.verticalLineTo(12.0f);
        r112.curveTo(22.0f, 11.45f, 21.55f, 11.0f, 21.0f, 11.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(18.01f, 17.09f);
        r115.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r115.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r115.lineToRelative(0.71f, 0.71f);
        r115.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r115.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r115.lineTo(18.01f, 17.09f);
        r115.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r116 = StrokeCap.Companion.getButt-KaPHkGw();
        int r117 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r118 = new PathBuilder();
        r118.moveTo(15.0f, 8.02f);
        r118.verticalLineTo(5.0f);
        r118.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r118.horizontalLineToRelative(-2.0f);
        r118.curveTo(9.9f, 3.0f, 9.0f, 3.9f, 9.0f, 5.0f);
        r118.verticalLineToRelative(3.02f);
        r118.curveToRelative(-1.43f, 1.08f, -2.28f, 2.9f, -1.91f, 4.91f);
        r118.curveToRelative(0.36f, 1.95f, 1.9f, 3.55f, 3.84f, 3.95f);
        r118.curveTo(14.16f, 17.56f, 17.0f, 15.11f, 17.0f, 12.0f);
        r118.curveTo(17.0f, 10.37f, 16.21f, 8.94f, 15.0f, 8.02f);
        r118.close();
        r118.moveTo(13.0f, 7.1f);
        r118.curveTo(12.68f, 7.04f, 12.34f, 7.0f, 12.0f, 7.0f);
        r118.reflectiveCurveToRelative(-0.68f, 0.04f, -1.0f, 0.1f);
        r118.verticalLineTo(5.0f);
        r118.horizontalLineToRelative(2.0f);
        r118.verticalLineTo(7.1f);
        r118.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r118.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r116, r117, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tungsten = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
