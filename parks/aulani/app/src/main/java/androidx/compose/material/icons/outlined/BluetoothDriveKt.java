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

/* JADX INFO: compiled from: BluetoothDrive.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bluetoothDrive", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BluetoothDrive", "Landroidx/compose/material/icons/Icons$Outlined;", "getBluetoothDrive", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BluetoothDriveKt {
    private static ImageVector _bluetoothDrive;

    static {
    }

    public static final ImageVector getBluetoothDrive(Icons.Outlined r20) {
        ImageVector r0 = _bluetoothDrive;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BluetoothDrive", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.5f, 14.5f);
        r12.moveToRelative(-1.5f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r12.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(15.5f, 14.5f);
        r15.moveToRelative(-1.5f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r16 = StrokeCap.Companion.getButt-KaPHkGw();
        int r17 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r18 = new PathBuilder();
        r18.moveTo(18.0f, 17.0f);
        r18.horizontalLineTo(4.0f);
        r18.verticalLineToRelative(-5.0f);
        r18.horizontalLineToRelative(11.0f);
        r18.verticalLineToRelative(-2.0f);
        r18.horizontalLineTo(4.81f);
        r18.lineToRelative(1.04f, -3.0f);
        r18.horizontalLineTo(15.0f);
        r18.verticalLineTo(5.0f);
        r18.horizontalLineTo(5.5f);
        r18.curveTo(4.84f, 5.0f, 4.29f, 5.42f, 4.08f, 6.01f);
        r18.lineTo(2.0f, 12.0f);
        r18.verticalLineToRelative(8.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r18.verticalLineToRelative(-1.0f);
        r18.horizontalLineToRelative(12.0f);
        r18.verticalLineToRelative(1.0f);
        r18.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r18.horizontalLineToRelative(1.0f);
        r18.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r18.verticalLineToRelative(-8.0f);
        r18.horizontalLineToRelative(-2.0f);
        r18.verticalLineTo(17.0f);
        r18.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r18.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r16, r17, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r9 = VectorKt.getDefaultFillType();
        Brush r19 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r110 = StrokeCap.Companion.getButt-KaPHkGw();
        int r111 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(22.0f, 3.85f);
        r2.lineTo(19.15f, 1.0f);
        r2.horizontalLineToRelative(-0.5f);
        r2.verticalLineToRelative(3.79f);
        r2.lineToRelative(-2.3f, -2.29f);
        r2.lineToRelative(-0.7f, 0.7f);
        r2.lineTo(18.44f, 6.0f);
        r2.lineToRelative(-2.79f, 2.79f);
        r2.lineToRelative(0.7f, 0.71f);
        r2.lineToRelative(2.3f, -2.3f);
        r2.verticalLineTo(11.0f);
        r2.horizontalLineToRelative(0.5f);
        r2.lineTo(22.0f, 8.14f);
        r2.lineTo(19.85f, 6.0f);
        r2.lineTo(22.0f, 3.85f);
        r2.close();
        r2.moveTo(19.65f, 2.91f);
        r2.lineToRelative(0.94f, 0.94f);
        r2.lineToRelative(-0.94f, 0.94f);
        r2.verticalLineTo(2.91f);
        r2.close();
        r2.moveTo(20.59f, 8.14f);
        r2.lineToRelative(-0.94f, 0.94f);
        r2.verticalLineTo(7.2f);
        r2.lineTo(20.59f, 8.14f);
        r2.close();
        ImageVector r21 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r9, "", r19, 1.0f, null, 1.0f, 1.0f, r110, r111, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bluetoothDrive = r21;
        Intrinsics.checkNotNull(r21);
        return r21;
    }
}
