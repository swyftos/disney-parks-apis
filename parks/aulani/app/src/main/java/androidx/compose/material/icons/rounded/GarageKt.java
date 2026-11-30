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

/* JADX INFO: compiled from: Garage.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_garage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Garage", "Landroidx/compose/material/icons/Icons$Rounded;", "getGarage", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GarageKt {
    private static ImageVector _garage;

    static {
    }

    public static final ImageVector getGarage(Icons.Rounded r20) {
        ImageVector r0 = _garage;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Garage", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.0f, 13.0f);
        r12.moveToRelative(-1.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r12.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.0f, 13.0f);
        r15.moveToRelative(-1.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f);
        r15.arcToRelative(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(8.33f, 7.5f);
        r2.lineToRelative(-0.66f, 2.0f);
        r2.lineToRelative(8.66f, 0.0f);
        r2.lineToRelative(-0.66f, -2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r18 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r19 = StrokeCap.Companion.getButt-KaPHkGw();
        int r110 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r111 = new PathBuilder();
        r111.moveTo(20.0f, 2.0f);
        r111.horizontalLineTo(4.0f);
        r111.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r111.verticalLineToRelative(16.0f);
        r111.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r111.horizontalLineToRelative(16.0f);
        r111.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r111.verticalLineTo(4.0f);
        r111.curveTo(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        r111.close();
        r111.moveTo(19.0f, 17.69f);
        r111.curveToRelative(0.0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f);
        r111.horizontalLineToRelative(-0.44f);
        r111.curveToRelative(-0.44f, 0.0f, -0.78f, -0.36f, -0.78f, -0.81f);
        r111.verticalLineTo(16.5f);
        r111.horizontalLineTo(7.0f);
        r111.verticalLineToRelative(1.19f);
        r111.curveToRelative(0.0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f);
        r111.horizontalLineTo(5.78f);
        r111.curveTo(5.35f, 18.5f, 5.0f, 18.14f, 5.0f, 17.69f);
        r111.verticalLineToRelative(-6.5f);
        r111.curveTo(5.82f, 8.72f, 6.34f, 7.16f, 6.56f, 6.5f);
        r111.curveToRelative(0.05f, -0.16f, 0.12f, -0.29f, 0.19f, -0.4f);
        r111.curveTo(6.77f, 6.08f, 6.78f, 6.06f, 6.8f, 6.04f);
        r111.curveTo(7.18f, 5.51f, 7.72f, 5.5f, 7.72f, 5.5f);
        r111.horizontalLineToRelative(8.56f);
        r111.curveToRelative(0.0f, 0.0f, 0.54f, 0.01f, 0.92f, 0.53f);
        r111.curveToRelative(0.02f, 0.03f, 0.03f, 0.05f, 0.05f, 0.07f);
        r111.curveToRelative(0.07f, 0.11f, 0.14f, 0.24f, 0.19f, 0.4f);
        r111.curveToRelative(0.22f, 0.66f, 0.74f, 2.23f, 1.56f, 4.69f);
        r111.verticalLineTo(17.69f);
        r111.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r111.getNodes(), r9, "", r18, 1.0f, null, 1.0f, 1.0f, r19, r110, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _garage = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
