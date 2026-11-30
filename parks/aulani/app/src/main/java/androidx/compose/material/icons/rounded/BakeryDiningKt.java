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

/* JADX INFO: compiled from: BakeryDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bakeryDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BakeryDining", "Landroidx/compose/material/icons/Icons$Rounded;", "getBakeryDining", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BakeryDiningKt {
    private static ImageVector _bakeryDining;

    static {
    }

    public static final ImageVector getBakeryDining(Icons.Rounded r19) {
        ImageVector r0 = _bakeryDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BakeryDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.77f, 8.55f);
        r12.lineTo(17.6f, 8.08f);
        r12.curveToRelative(-0.62f, -0.25f, -1.31f, 0.17f, -1.37f, 0.84f);
        r12.lineToRelative(-0.74f, 8.08f);
        r12.horizontalLineTo(17.0f);
        r12.lineToRelative(2.6f, -6.5f);
        r12.curveTo(19.91f, 9.73f, 19.54f, 8.85f, 18.77f, 8.55f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(6.4f, 8.08f);
        r15.lineTo(5.23f, 8.55f);
        r15.curveTo(4.46f, 8.85f, 4.09f, 9.73f, 4.4f, 10.5f);
        r15.lineToRelative(2.6f, 6.5f);
        r15.horizontalLineToRelative(1.5f);
        r15.lineTo(7.76f, 8.92f);
        r15.curveTo(7.7f, 8.25f, 7.02f, 7.83f, 6.4f, 8.08f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(13.36f, 6.0f);
        r18.horizontalLineToRelative(-2.71f);
        r18.curveTo(9.76f, 6.0f, 9.07f, 6.76f, 9.15f, 7.64f);
        r18.lineTo(10.0f, 16.99f);
        r18.horizontalLineToRelative(4.0f);
        r18.lineToRelative(0.85f, -9.36f);
        r18.curveTo(14.93f, 6.76f, 14.24f, 6.0f, 13.36f, 6.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(3.18f, 13.72f);
        r112.lineToRelative(-1.0f, 1.93f);
        r112.curveToRelative(-0.19f, 0.36f, -0.23f, 0.78f, -0.12f, 1.19f);
        r112.curveToRelative(0.29f, 1.01f, 1.43f, 1.41f, 2.38f, 0.94f);
        r112.lineToRelative(1.05f, -0.52f);
        r112.lineToRelative(-1.4f, -3.49f);
        r112.curveTo(3.93f, 13.37f, 3.38f, 13.34f, 3.18f, 13.72f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(21.82f, 15.65f);
        r115.lineToRelative(-1.0f, -1.93f);
        r115.curveToRelative(-0.2f, -0.38f, -0.75f, -0.35f, -0.91f, 0.04f);
        r115.lineToRelative(-1.4f, 3.49f);
        r115.lineToRelative(1.05f, 0.52f);
        r115.curveToRelative(0.94f, 0.47f, 2.09f, 0.07f, 2.38f, -0.94f);
        r115.curveTo(22.05f, 16.43f, 22.01f, 16.01f, 21.82f, 15.65f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bakeryDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
