package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: PhoneBluetoothSpeaker.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_phoneBluetoothSpeaker", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhoneBluetoothSpeaker", "Landroidx/compose/material/icons/Icons$Sharp;", "getPhoneBluetoothSpeaker", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhoneBluetoothSpeakerKt {
    private static ImageVector _phoneBluetoothSpeaker;

    static {
    }

    public static final ImageVector getPhoneBluetoothSpeaker(Icons.Sharp r19) {
        ImageVector r0 = _phoneBluetoothSpeaker;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.PhoneBluetoothSpeaker", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.71f, 9.5f);
        r12.lineTo(17.0f, 7.21f);
        r12.lineTo(17.0f, 11.0f);
        r12.horizontalLineToRelative(0.5f);
        r12.lineToRelative(2.85f, -2.85f);
        r12.lineTo(18.21f, 6.0f);
        r12.lineToRelative(2.15f, -2.15f);
        r12.lineTo(17.5f, 1.0f);
        r12.lineTo(17.0f, 1.0f);
        r12.verticalLineToRelative(3.79f);
        r12.lineTo(14.71f, 2.5f);
        r12.lineToRelative(-0.71f, 0.71f);
        r12.lineTo(16.79f, 6.0f);
        r12.lineTo(14.0f, 8.79f);
        r12.lineToRelative(0.71f, 0.71f);
        r12.close();
        r12.moveTo(18.0f, 2.91f);
        r12.lineToRelative(0.94f, 0.94f);
        r12.lineToRelative(-0.94f, 0.94f);
        r12.lineTo(18.0f, 2.91f);
        r12.close();
        r12.moveTo(18.0f, 7.21f);
        r12.lineToRelative(0.94f, 0.94f);
        r12.lineToRelative(-0.94f, 0.94f);
        r12.lineTo(18.0f, 7.21f);
        r12.close();
        r12.moveTo(21.0f, 15.46f);
        r12.lineToRelative(-5.27f, -0.61f);
        r12.lineToRelative(-2.52f, 2.52f);
        r12.curveToRelative(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        r12.lineToRelative(2.53f, -2.53f);
        r12.lineTo(8.54f, 3.0f);
        r12.lineTo(3.03f, 3.0f);
        r12.curveTo(2.45f, 13.18f, 10.82f, 21.55f, 21.0f, 20.97f);
        r12.verticalLineToRelative(-5.51f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phoneBluetoothSpeaker = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
