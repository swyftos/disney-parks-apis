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

/* JADX INFO: compiled from: AutoMode.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_autoMode", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AutoMode", "Landroidx/compose/material/icons/Icons$Outlined;", "getAutoMode", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AutoModeKt {
    private static ImageVector _autoMode;

    static {
    }

    public static final ImageVector getAutoMode(Icons.Outlined r19) {
        ImageVector r0 = _autoMode;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AutoMode", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.03f, 3.56f);
        r12.curveToRelative(-1.67f, -1.39f, -3.74f, -2.3f, -6.03f, -2.51f);
        r12.verticalLineToRelative(2.01f);
        r12.curveToRelative(1.73f, 0.19f, 3.31f, 0.88f, 4.61f, 1.92f);
        r12.lineTo(19.03f, 3.56f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(11.0f, 3.06f);
        r15.verticalLineTo(1.05f);
        r15.curveTo(8.71f, 1.25f, 6.64f, 2.17f, 4.97f, 3.56f);
        r15.lineToRelative(1.42f, 1.42f);
        r15.curveTo(7.69f, 3.94f, 9.27f, 3.25f, 11.0f, 3.06f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(4.98f, 6.39f);
        r18.lineTo(3.56f, 4.97f);
        r18.curveTo(2.17f, 6.64f, 1.26f, 8.71f, 1.05f, 11.0f);
        r18.horizontalLineToRelative(2.01f);
        r18.curveTo(3.25f, 9.27f, 3.94f, 7.69f, 4.98f, 6.39f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(20.94f, 11.0f);
        r112.horizontalLineToRelative(2.01f);
        r112.curveToRelative(-0.21f, -2.29f, -1.12f, -4.36f, -2.51f, -6.03f);
        r112.lineToRelative(-1.42f, 1.42f);
        r112.curveTo(20.06f, 7.69f, 20.75f, 9.27f, 20.94f, 11.0f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(7.0f, 12.0f);
        r2.lineToRelative(3.44f, 1.56f);
        r2.lineToRelative(1.56f, 3.44f);
        r2.lineToRelative(1.56f, -3.44f);
        r2.lineToRelative(3.44f, -1.56f);
        r2.lineToRelative(-3.44f, -1.56f);
        r2.lineToRelative(-1.56f, -3.44f);
        r2.lineToRelative(-1.56f, 3.44f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r23 = VectorKt.getDefaultFillType();
        Brush r24 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r115 = StrokeCap.Companion.getButt-KaPHkGw();
        int r116 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r117 = new PathBuilder();
        r117.moveTo(12.0f, 21.0f);
        r117.curveToRelative(-3.11f, 0.0f, -5.85f, -1.59f, -7.46f, -4.0f);
        r117.horizontalLineTo(7.0f);
        r117.verticalLineToRelative(-2.0f);
        r117.horizontalLineTo(1.0f);
        r117.verticalLineToRelative(6.0f);
        r117.horizontalLineToRelative(2.0f);
        r117.verticalLineToRelative(-2.7f);
        r117.curveToRelative(1.99f, 2.84f, 5.27f, 4.7f, 9.0f, 4.7f);
        r117.curveToRelative(4.87f, 0.0f, 9.0f, -3.17f, 10.44f, -7.56f);
        r117.lineToRelative(-1.96f, -0.45f);
        r117.curveTo(19.25f, 18.48f, 15.92f, 21.0f, 12.0f, 21.0f);
        r117.close();
        ImageVector r25 = ImageVector.Builder.addPath-oIyEayM$default(r1, r117.getNodes(), r23, "", r24, 1.0f, null, 1.0f, 1.0f, r115, r116, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _autoMode = r25;
        Intrinsics.checkNotNull(r25);
        return r25;
    }
}
