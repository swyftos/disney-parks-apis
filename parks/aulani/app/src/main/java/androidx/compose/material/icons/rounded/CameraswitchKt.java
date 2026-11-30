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

/* JADX INFO: compiled from: Cameraswitch.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_cameraswitch", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Cameraswitch", "Landroidx/compose/material/icons/Icons$Rounded;", "getCameraswitch", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CameraswitchKt {
    private static ImageVector _cameraswitch;

    static {
    }

    public static final ImageVector getCameraswitch(Icons.Rounded r19) {
        ImageVector r0 = _cameraswitch;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Cameraswitch", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.0f, 7.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.lineTo(9.0f, 7.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveTo(6.9f, 7.0f, 6.0f, 7.9f, 6.0f, 9.0f);
        r12.verticalLineToRelative(6.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(9.0f);
        r12.curveTo(18.0f, 7.9f, 17.1f, 7.0f, 16.0f, 7.0f);
        r12.close();
        r12.moveTo(12.0f, 14.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.curveTo(14.0f, 13.1f, 13.1f, 14.0f, 12.0f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(9.45f, 0.28f);
        r15.curveTo(9.05f, 0.36f, 8.9f, 0.84f, 9.19f, 1.12f);
        r15.lineToRelative(3.01f, 3.01f);
        r15.curveToRelative(0.32f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        r15.verticalLineTo(2.04f);
        r15.curveToRelative(4.45f, 0.44f, 8.06f, 3.82f, 8.84f, 8.17f);
        r15.curveToRelative(0.08f, 0.46f, 0.5f, 0.78f, 0.97f, 0.78f);
        r15.curveToRelative(0.62f, 0.0f, 1.09f, -0.57f, 0.98f, -1.18f);
        r15.curveTo(22.61f, 2.89f, 15.79f, -1.12f, 9.45f, 0.28f);
        r15.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(11.8f, 19.87f);
        r18.curveToRelative(-0.32f, -0.32f, -0.85f, -0.09f, -0.85f, 0.35f);
        r18.verticalLineToRelative(1.74f);
        r18.curveToRelative(-4.45f, -0.44f, -8.06f, -3.82f, -8.84f, -8.17f);
        r18.curveToRelative(-0.08f, -0.46f, -0.5f, -0.78f, -0.97f, -0.78f);
        r18.curveToRelative(-0.62f, 0.0f, -1.09f, 0.57f, -0.98f, 1.18f);
        r18.curveToRelative(1.24f, 6.92f, 8.06f, 10.93f, 14.4f, 9.53f);
        r18.curveToRelative(0.39f, -0.09f, 0.55f, -0.56f, 0.26f, -0.85f);
        r18.lineTo(11.8f, 19.87f);
        r18.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _cameraswitch = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
