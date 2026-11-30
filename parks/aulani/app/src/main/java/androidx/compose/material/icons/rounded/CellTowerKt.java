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

/* JADX INFO: compiled from: CellTower.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cellTower", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CellTower", "Landroidx/compose/material/icons/Icons$Rounded;", "getCellTower", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CellTowerKt {
    private static ImageVector _cellTower;

    static {
    }

    public static final ImageVector getCellTower(Icons.Rounded r19) {
        ImageVector r0 = _cellTower;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CellTower", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.9f, 14.1f);
        r12.lineToRelative(0.09f, -0.09f);
        r12.curveToRelative(0.27f, -0.27f, 0.32f, -0.71f, 0.08f, -1.01f);
        r12.curveTo(7.36f, 12.09f, 7.0f, 11.01f, 7.0f, 10.0f);
        r12.curveToRelative(0.0f, -1.08f, 0.35f, -2.16f, 1.04f, -3.01f);
        r12.curveToRelative(0.25f, -0.3f, 0.21f, -0.75f, -0.07f, -1.02f);
        r12.lineTo(7.9f, 5.9f);
        r12.curveTo(7.56f, 5.56f, 7.0f, 5.6f, 6.7f, 5.98f);
        r12.curveTo(5.79f, 7.16f, 5.3f, 8.58f, 5.3f, 10.0f);
        r12.curveToRelative(0.0f, 1.42f, 0.49f, 2.84f, 1.4f, 4.02f);
        r12.curveTo(7.0f, 14.4f, 7.56f, 14.44f, 7.9f, 14.1f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.51f, 3.49f);
        r15.lineToRelative(-0.08f, 0.08f);
        r15.curveToRelative(-0.3f, 0.3f, -0.29f, 0.76f, -0.03f, 1.08f);
        r15.curveToRelative(1.26f, 1.53f, 1.9f, 3.48f, 1.9f, 5.35f);
        r15.curveToRelative(0.0f, 1.87f, -0.63f, 3.81f, -1.9f, 5.35f);
        r15.curveToRelative(-0.28f, 0.33f, -0.23f, 0.83f, 0.08f, 1.14f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.35f, 0.35f, 0.93f, 0.31f, 1.24f, -0.07f);
        r15.curveTo(21.29f, 14.54f, 22.0f, 12.31f, 22.0f, 10.0f);
        r15.curveToRelative(0.0f, -2.32f, -0.79f, -4.55f, -2.31f, -6.43f);
        r15.curveTo(19.39f, 3.2f, 18.84f, 3.16f, 18.51f, 3.49f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(5.57f, 3.57f);
        r18.lineTo(5.49f, 3.49f);
        r18.curveTo(5.16f, 3.16f, 4.61f, 3.2f, 4.31f, 3.57f);
        r18.curveTo(2.79f, 5.45f, 2.0f, 7.68f, 2.0f, 10.0f);
        r18.curveToRelative(0.0f, 2.32f, 0.79f, 4.55f, 2.31f, 6.43f);
        r18.curveToRelative(0.3f, 0.37f, 0.85f, 0.42f, 1.18f, 0.08f);
        r18.lineToRelative(0.08f, -0.08f);
        r18.curveToRelative(0.3f, -0.3f, 0.29f, -0.76f, 0.03f, -1.08f);
        r18.curveTo(4.33f, 13.81f, 3.7f, 11.87f, 3.7f, 10.0f);
        r18.curveToRelative(0.0f, -1.87f, 0.63f, -3.81f, 1.9f, -5.35f);
        r18.curveTo(5.86f, 4.33f, 5.87f, 3.87f, 5.57f, 3.57f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(16.07f, 14.07f);
        r112.curveToRelative(0.36f, 0.36f, 0.95f, 0.32f, 1.26f, -0.09f);
        r112.curveToRelative(0.9f, -1.18f, 1.37f, -2.58f, 1.37f, -3.98f);
        r112.curveToRelative(-0.08f, -1.41f, -0.51f, -2.83f, -1.4f, -4.01f);
        r112.curveToRelative(-0.29f, -0.39f, -0.86f, -0.43f, -1.2f, -0.09f);
        r112.lineToRelative(-0.08f, 0.08f);
        r112.curveToRelative(-0.27f, 0.27f, -0.32f, 0.71f, -0.08f, 1.01f);
        r112.curveTo(16.64f, 7.91f, 17.0f, 8.99f, 17.0f, 10.0f);
        r112.curveToRelative(0.0f, 1.07f, -0.34f, 2.13f, -1.01f, 2.98f);
        r112.curveTo(15.73f, 13.3f, 15.77f, 13.77f, 16.07f, 14.07f);
        r112.lineTo(16.07f, 14.07f);
        r112.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r21 = VectorKt.getDefaultFillType();
        Brush r22 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r113 = StrokeCap.Companion.getButt-KaPHkGw();
        int r114 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r115 = new PathBuilder();
        r115.moveTo(14.5f, 10.0f);
        r115.curveToRelative(0.0f, -1.6f, -1.51f, -2.85f, -3.18f, -2.41f);
        r115.curveToRelative(-0.8f, 0.21f, -1.46f, 0.85f, -1.7f, 1.65f);
        r115.curveToRelative(-0.32f, 1.06f, 0.06f, 2.04f, 0.76f, 2.64f);
        r115.lineToRelative(-2.96f, 8.87f);
        r115.curveTo(7.21f, 21.37f, 7.67f, 22.0f, 8.32f, 22.0f);
        r115.horizontalLineToRelative(0.0f);
        r115.curveToRelative(0.41f, 0.0f, 0.77f, -0.26f, 0.9f, -0.65f);
        r115.lineTo(9.67f, 20.0f);
        r115.horizontalLineToRelative(4.67f);
        r115.lineToRelative(0.45f, 1.35f);
        r115.curveToRelative(0.13f, 0.39f, 0.49f, 0.65f, 0.9f, 0.65f);
        r115.horizontalLineToRelative(0.0f);
        r115.curveToRelative(0.65f, 0.0f, 1.1f, -0.63f, 0.9f, -1.25f);
        r115.lineToRelative(-2.96f, -8.87f);
        r115.curveTo(14.16f, 11.42f, 14.5f, 10.76f, 14.5f, 10.0f);
        r115.close();
        r115.moveTo(10.33f, 18.0f);
        r115.lineTo(12.0f, 13.0f);
        r115.lineToRelative(1.67f, 5.0f);
        r115.horizontalLineTo(10.33f);
        r115.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r115.getNodes(), r21, "", r22, 1.0f, null, 1.0f, 1.0f, r113, r114, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cellTower = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
