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

/* JADX INFO: compiled from: BluetoothDrive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bluetoothDrive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BluetoothDrive", "Landroidx/compose/material/icons/Icons$Rounded;", "getBluetoothDrive", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BluetoothDriveKt {
    private static ImageVector _bluetoothDrive;

    static {
    }

    public static final ImageVector getBluetoothDrive(Icons.Rounded r19) {
        ImageVector r0 = _bluetoothDrive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.BluetoothDrive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.85f, 6.0f);
        r12.lineToRelative(1.8f, -1.8f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineTo(19.5f, 1.36f);
        r12.curveToRelative(-0.32f, -0.31f, -0.85f, -0.09f, -0.85f, 0.35f);
        r12.verticalLineToRelative(3.08f);
        r12.lineTo(16.7f, 2.85f);
        r12.curveToRelative(-0.19f, -0.19f, -0.51f, -0.19f, -0.7f, 0.0f);
        r12.curveToRelative(-0.19f, 0.19f, -0.19f, 0.51f, 0.0f, 0.7f);
        r12.lineTo(18.44f, 6.0f);
        r12.lineTo(16.0f, 8.44f);
        r12.curveToRelative(-0.19f, 0.19f, -0.19f, 0.5f, 0.0f, 0.7f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.19f, 0.2f, 0.51f, 0.2f, 0.7f, 0.0f);
        r12.lineToRelative(1.95f, -1.95f);
        r12.verticalLineToRelative(3.09f);
        r12.curveToRelative(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        r12.lineToRelative(2.14f, -2.15f);
        r12.curveToRelative(0.2f, -0.2f, 0.19f, -0.51f, 0.0f, -0.71f);
        r12.lineTo(19.85f, 6.0f);
        r12.close();
        r12.moveTo(19.65f, 2.91f);
        r12.lineToRelative(0.94f, 0.94f);
        r12.lineToRelative(-0.94f, 0.94f);
        r12.verticalLineTo(2.91f);
        r12.close();
        r12.moveTo(19.65f, 9.08f);
        r12.verticalLineTo(7.2f);
        r12.lineToRelative(0.94f, 0.94f);
        r12.lineTo(19.65f, 9.08f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.0f, 10.0f);
        r15.horizontalLineTo(4.81f);
        r15.lineToRelative(1.04f, -3.0f);
        r15.horizontalLineTo(15.0f);
        r15.verticalLineTo(5.0f);
        r15.horizontalLineTo(5.5f);
        r15.curveTo(4.84f, 5.0f, 4.29f, 5.42f, 4.08f, 6.01f);
        r15.lineTo(2.0f, 12.0f);
        r15.verticalLineToRelative(7.5f);
        r15.curveTo(2.0f, 20.33f, 2.67f, 21.0f, 3.5f, 21.0f);
        r15.reflectiveCurveTo(5.0f, 20.33f, 5.0f, 19.5f);
        r15.verticalLineTo(19.0f);
        r15.horizontalLineToRelative(12.0f);
        r15.verticalLineToRelative(0.5f);
        r15.curveToRelative(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        r15.reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f);
        r15.verticalLineTo(12.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.curveTo(15.9f, 12.0f, 15.0f, 11.1f, 15.0f, 10.0f);
        r15.close();
        r15.moveTo(6.5f, 16.0f);
        r15.curveTo(5.67f, 16.0f, 5.0f, 15.33f, 5.0f, 14.5f);
        r15.reflectiveCurveTo(5.67f, 13.0f, 6.5f, 13.0f);
        r15.reflectiveCurveTo(8.0f, 13.67f, 8.0f, 14.5f);
        r15.reflectiveCurveTo(7.33f, 16.0f, 6.5f, 16.0f);
        r15.close();
        r15.moveTo(15.5f, 16.0f);
        r15.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r15.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r15.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r15.reflectiveCurveTo(16.33f, 16.0f, 15.5f, 16.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bluetoothDrive = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
