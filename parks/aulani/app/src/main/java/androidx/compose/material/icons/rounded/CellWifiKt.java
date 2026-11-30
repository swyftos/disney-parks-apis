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

/* JADX INFO: compiled from: CellWifi.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cellWifi", "Landroidx/compose/ui/graphics/vector/ImageVector;", "CellWifi", "Landroidx/compose/material/icons/Icons$Rounded;", "getCellWifi", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CellWifiKt {
    private static ImageVector _cellWifi;

    static {
    }

    public static final ImageVector getCellWifi(Icons.Rounded r19) {
        ImageVector r0 = _cellWifi;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.CellWifi", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.29f, 7.68f);
        r12.lineTo(7.7f, 20.29f);
        r12.curveTo(7.07f, 20.92f, 7.52f, 22.0f, 8.41f, 22.0f);
        r12.horizontalLineTo(21.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(8.39f);
        r12.curveTo(22.0f, 7.5f, 20.92f, 7.05f, 20.29f, 7.68f);
        r12.close();
        r12.moveTo(20.0f, 20.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-7.22f);
        r12.lineToRelative(2.0f, -2.0f);
        r12.verticalLineTo(20.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.61f, 10.68f);
        r15.curveToRelative(-0.28f, 0.17f, -0.32f, 0.56f, -0.09f, 0.79f);
        r15.lineToRelative(0.82f, 0.82f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.lineToRelative(0.82f, -0.82f);
        r15.curveToRelative(0.23f, -0.23f, 0.18f, -0.62f, -0.09f, -0.79f);
        r15.curveTo(11.61f, 10.14f, 10.49f, 10.14f, 9.61f, 10.68f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(8.42f, 9.3f);
        r18.curveToRelative(1.57f, -1.12f, 3.7f, -1.12f, 5.27f, 0.0f);
        r18.curveToRelative(0.36f, 0.26f, 0.85f, 0.22f, 1.16f, -0.1f);
        r18.curveToRelative(0.39f, -0.39f, 0.35f, -1.06f, -0.1f, -1.38f);
        r18.curveToRelative(-2.2f, -1.57f, -5.19f, -1.57f, -7.4f, 0.0f);
        r18.curveTo(6.9f, 8.14f, 6.85f, 8.81f, 7.25f, 9.2f);
        r18.curveTo(7.57f, 9.52f, 8.06f, 9.56f, 8.42f, 9.3f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(16.26f, 6.69f);
        r112.curveToRelative(0.34f, 0.28f, 0.83f, 0.28f, 1.14f, -0.03f);
        r112.lineToRelative(0.12f, -0.12f);
        r112.curveToRelative(0.35f, -0.35f, 0.31f, -0.92f, -0.08f, -1.24f);
        r112.curveToRelative(-3.67f, -3.05f, -9.02f, -3.07f, -12.7f, -0.06f);
        r112.curveTo(4.31f, 5.59f, 4.27f, 6.23f, 4.66f, 6.61f);
        r112.curveTo(4.98f, 6.94f, 5.5f, 6.98f, 5.85f, 6.69f);
        r112.curveTo(8.86f, 4.21f, 13.25f, 4.21f, 16.26f, 6.69f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cellWifi = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
