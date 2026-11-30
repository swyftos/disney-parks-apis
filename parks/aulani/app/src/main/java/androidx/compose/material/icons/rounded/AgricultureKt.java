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

/* JADX INFO: compiled from: Agriculture.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_agriculture", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Agriculture", "Landroidx/compose/material/icons/Icons$Rounded;", "getAgriculture", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AgricultureKt {
    private static ImageVector _agriculture;

    static {
    }

    public static final ImageVector getAgriculture(Icons.Rounded r19) {
        ImageVector r0 = _agriculture;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Agriculture", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.5f, 11.97f);
        r12.curveToRelative(0.93f, 0.0f, 1.78f, 0.28f, 2.5f, 0.76f);
        r12.verticalLineTo(7.97f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineToRelative(-6.29f);
        r12.lineToRelative(-1.06f, -1.06f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.reflectiveCurveToRelative(-0.51f, -0.2f, -0.71f, 0.0f);
        r12.lineToRelative(-2.83f, 2.83f);
        r12.curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(13.0f, 6.68f);
        r12.verticalLineToRelative(2.29f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineToRelative(-0.54f);
        r12.curveToRelative(0.95f, 1.06f, 1.54f, 2.46f, 1.54f, 4.0f);
        r12.curveToRelative(0.0f, 0.34f, -0.04f, 0.67f, -0.09f, 1.0f);
        r12.horizontalLineToRelative(3.14f);
        r12.curveTo(15.3f, 13.73f, 17.19f, 11.97f, 19.5f, 11.97f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.5f, 12.97f);
        r15.curveToRelative(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        r15.reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f);
        r15.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r15.reflectiveCurveTo(21.43f, 12.97f, 19.5f, 12.97f);
        r15.close();
        r15.moveTo(19.5f, 17.97f);
        r15.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r15.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r15.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r15.reflectiveCurveTo(20.33f, 17.97f, 19.5f, 17.97f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(4.0f, 8.97f);
        r18.horizontalLineToRelative(5.0f);
        r18.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r18.horizontalLineTo(4.0f);
        r18.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r18.curveTo(3.0f, 8.53f, 3.45f, 8.97f, 4.0f, 8.97f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(9.83f, 13.79f);
        r112.lineToRelative(-0.18f, -0.47f);
        r112.lineToRelative(0.93f, -0.35f);
        r112.curveToRelative(-0.46f, -1.06f, -1.28f, -1.91f, -2.31f, -2.43f);
        r112.lineToRelative(-0.4f, 0.89f);
        r112.lineToRelative(-0.46f, -0.21f);
        r112.lineToRelative(0.4f, -0.9f);
        r112.curveTo(7.26f, 10.11f, 6.64f, 9.97f, 6.0f, 9.97f);
        r112.curveToRelative(-0.53f, 0.0f, -1.04f, 0.11f, -1.52f, 0.26f);
        r112.lineToRelative(0.34f, 0.91f);
        r112.lineToRelative(-0.47f, 0.18f);
        r112.lineTo(4.0f, 10.4f);
        r112.curveToRelative(-1.06f, 0.46f, -1.91f, 1.28f, -2.43f, 2.31f);
        r112.lineToRelative(0.89f, 0.4f);
        r112.lineToRelative(-0.21f, 0.46f);
        r112.lineToRelative(-0.9f, -0.4f);
        r112.curveTo(1.13f, 13.72f, 1.0f, 14.33f, 1.0f, 14.97f);
        r112.curveToRelative(0.0f, 0.53f, 0.11f, 1.04f, 0.26f, 1.52f);
        r112.lineToRelative(0.91f, -0.34f);
        r112.lineToRelative(0.18f, 0.47f);
        r112.lineToRelative(-0.93f, 0.35f);
        r112.curveToRelative(0.46f, 1.06f, 1.28f, 1.91f, 2.31f, 2.43f);
        r112.lineToRelative(0.4f, -0.89f);
        r112.lineToRelative(0.46f, 0.21f);
        r112.lineToRelative(-0.4f, 0.9f);
        r112.curveToRelative(0.57f, 0.22f, 1.18f, 0.35f, 1.82f, 0.35f);
        r112.curveToRelative(0.53f, 0.0f, 1.04f, -0.11f, 1.52f, -0.26f);
        r112.lineTo(7.18f, 18.8f);
        r112.lineToRelative(0.47f, -0.18f);
        r112.lineTo(8.0f, 19.55f);
        r112.curveToRelative(1.06f, -0.46f, 1.91f, -1.28f, 2.43f, -2.31f);
        r112.lineToRelative(-0.89f, -0.4f);
        r112.lineToRelative(0.21f, -0.46f);
        r112.lineToRelative(0.9f, 0.4f);
        r112.curveToRelative(0.22f, -0.57f, 0.35f, -1.18f, 0.35f, -1.82f);
        r112.curveToRelative(0.0f, -0.53f, -0.11f, -1.04f, -0.26f, -1.52f);
        r112.lineTo(9.83f, 13.79f);
        r112.close();
        r112.moveTo(7.15f, 17.75f);
        r112.curveToRelative(-1.53f, 0.63f, -3.29f, -0.09f, -3.92f, -1.62f);
        r112.curveToRelative(-0.63f, -1.53f, 0.09f, -3.29f, 1.62f, -3.92f);
        r112.curveToRelative(1.53f, -0.63f, 3.29f, 0.09f, 3.92f, 1.62f);
        r112.curveTo(9.41f, 15.36f, 8.68f, 17.11f, 7.15f, 17.75f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _agriculture = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
