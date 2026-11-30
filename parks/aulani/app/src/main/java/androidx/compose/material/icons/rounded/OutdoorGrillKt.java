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

/* JADX INFO: compiled from: OutdoorGrill.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_outdoorGrill", "Landroidx/compose/ui/graphics/vector/ImageVector;", "OutdoorGrill", "Landroidx/compose/material/icons/Icons$Rounded;", "getOutdoorGrill", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OutdoorGrillKt {
    private static ImageVector _outdoorGrill;

    static {
    }

    public static final ImageVector getOutdoorGrill(Icons.Rounded r19) {
        ImageVector r0 = _outdoorGrill;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.OutdoorGrill", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 22.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-1.34f, -3.0f, -3.0f, -3.0f);
        r12.curveToRelative(-1.3f, 0.0f, -2.4f, 0.84f, -2.82f, 2.0f);
        r12.horizontalLineTo(9.14f);
        r12.lineToRelative(1.99f, -3.06f);
        r12.curveTo(11.42f, 14.98f, 11.71f, 15.0f, 12.0f, 15.0f);
        r12.reflectiveCurveToRelative(0.58f, -0.02f, 0.87f, -0.06f);
        r12.lineToRelative(1.02f, 1.57f);
        r12.curveToRelative(0.42f, -0.53f, 0.96f, -0.95f, 1.6f, -1.21f);
        r12.lineToRelative(-0.6f, -0.93f);
        r12.curveToRelative(2.1f, -0.95f, 3.64f, -2.9f, 4.02f, -5.24f);
        r12.curveTo(19.01f, 8.54f, 18.52f, 8.0f, 17.92f, 8.0f);
        r12.curveTo(15.31f, 8.0f, 8.69f, 8.0f, 6.08f, 8.0f);
        r12.curveTo(5.48f, 8.0f, 4.99f, 8.54f, 5.09f, 9.14f);
        r12.curveToRelative(0.38f, 2.34f, 1.93f, 4.29f, 4.02f, 5.24f);
        r12.lineToRelative(-3.95f, 6.08f);
        r12.curveToRelative(-0.3f, 0.46f, -0.17f, 1.08f, 0.29f, 1.38f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.46f, 0.3f, 1.08f, 0.17f, 1.38f, -0.29f);
        r12.lineToRelative(1.0f, -1.55f);
        r12.horizontalLineToRelative(6.34f);
        r12.curveTo(14.6f, 21.16f, 15.7f, 22.0f, 17.0f, 22.0f);
        r12.close();
        r12.moveTo(17.0f, 18.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.curveTo(16.0f, 18.45f, 16.45f, 18.0f, 17.0f, 18.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.5f, 6.47f);
        r15.curveTo(9.48f, 6.75f, 9.68f, 7.0f, 9.96f, 7.0f);
        r15.horizontalLineTo(10.0f);
        r15.curveToRelative(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        r15.curveToRelative(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        r15.curveTo(9.16f, 3.61f, 8.92f, 3.35f, 8.99f, 2.49f);
        r15.curveTo(9.02f, 2.23f, 8.8f, 2.0f, 8.53f, 2.0f);
        r15.horizontalLineTo(8.48f);
        r15.curveTo(8.24f, 2.0f, 8.03f, 2.19f, 8.01f, 2.43f);
        r15.curveToRelative(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        r15.curveTo(9.15f, 5.17f, 9.6f, 5.52f, 9.5f, 6.47f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(11.99f, 6.47f);
        r18.curveTo(11.96f, 6.75f, 12.17f, 7.0f, 12.45f, 7.0f);
        r18.horizontalLineToRelative(0.03f);
        r18.curveToRelative(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        r18.curveToRelative(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        r18.curveToRelative(-0.36f, -0.43f, -0.61f, -0.69f, -0.53f, -1.55f);
        r18.curveTo(11.5f, 2.23f, 11.28f, 2.0f, 11.01f, 2.0f);
        r18.horizontalLineToRelative(-0.05f);
        r18.curveToRelative(-0.24f, 0.0f, -0.45f, 0.19f, -0.47f, 0.43f);
        r18.curveToRelative(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        r18.curveTo(11.63f, 5.17f, 12.08f, 5.52f, 11.99f, 6.47f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r20 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r112 = new PathBuilder();
        r112.moveTo(14.5f, 6.47f);
        r112.curveTo(14.48f, 6.75f, 14.68f, 7.0f, 14.96f, 7.0f);
        r112.horizontalLineTo(15.0f);
        r112.curveToRelative(0.24f, 0.0f, 0.44f, -0.18f, 0.46f, -0.42f);
        r112.curveToRelative(0.1f, -0.87f, 0.04f, -1.39f, -0.94f, -2.54f);
        r112.curveToRelative(-0.36f, -0.43f, -0.61f, -0.69f, -0.53f, -1.55f);
        r112.curveTo(14.02f, 2.23f, 13.8f, 2.0f, 13.53f, 2.0f);
        r112.horizontalLineToRelative(-0.05f);
        r112.curveToRelative(-0.24f, 0.0f, -0.45f, 0.19f, -0.47f, 0.43f);
        r112.curveToRelative(-0.08f, 0.93f, 0.2f, 1.74f, 0.95f, 2.53f);
        r112.curveTo(14.15f, 5.17f, 14.6f, 5.52f, 14.5f, 6.47f);
        r112.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r112.getNodes(), r9, "", r20, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _outdoorGrill = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
