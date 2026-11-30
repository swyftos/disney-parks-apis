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

/* JADX INFO: compiled from: PhoneBluetoothSpeaker.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_phoneBluetoothSpeaker", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhoneBluetoothSpeaker", "Landroidx/compose/material/icons/Icons$Rounded;", "getPhoneBluetoothSpeaker", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhoneBluetoothSpeakerKt {
    private static ImageVector _phoneBluetoothSpeaker;

    static {
    }

    public static final ImageVector getPhoneBluetoothSpeaker(Icons.Rounded r19) {
        ImageVector r0 = _phoneBluetoothSpeaker;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.PhoneBluetoothSpeaker", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.23f, 15.26f);
        r12.lineToRelative(-2.54f, -0.29f);
        r12.curveToRelative(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        r12.lineToRelative(-1.84f, 1.84f);
        r12.curveToRelative(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        r12.lineToRelative(1.85f, -1.85f);
        r12.curveToRelative(0.43f, -0.43f, 0.64f, -1.03f, 0.57f, -1.64f);
        r12.lineToRelative(-0.29f, -2.52f);
        r12.curveToRelative(-0.12f, -1.01f, -0.97f, -1.77f, -1.99f, -1.77f);
        r12.lineTo(5.03f, 3.01f);
        r12.curveToRelative(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        r12.curveToRelative(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f);
        r12.curveToRelative(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        r12.verticalLineToRelative(-1.73f);
        r12.curveToRelative(0.01f, -1.01f, -0.75f, -1.86f, -1.76f, -1.98f);
        r12.close();
        r12.moveTo(16.79f, 6.01f);
        r12.lineToRelative(-2.45f, 2.45f);
        r12.curveToRelative(-0.2f, 0.2f, -0.2f, 0.52f, 0.0f, 0.71f);
        r12.curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0.0f);
        r12.lineTo(17.0f, 7.23f);
        r12.verticalLineToRelative(3.15f);
        r12.curveToRelative(0.0f, 0.2f, 0.12f, 0.39f, 0.31f, 0.47f);
        r12.curveToRelative(0.06f, 0.03f, 0.13f, 0.04f, 0.19f, 0.04f);
        r12.curveToRelative(0.13f, 0.0f, 0.26f, -0.05f, 0.36f, -0.15f);
        r12.lineToRelative(2.18f, -2.18f);
        r12.curveToRelative(0.2f, -0.2f, 0.2f, -0.52f, 0.0f, -0.71f);
        r12.lineToRelative(-1.83f, -1.83f);
        r12.lineToRelative(1.83f, -1.83f);
        r12.curveToRelative(0.09f, -0.09f, 0.15f, -0.22f, 0.15f, -0.36f);
        r12.reflectiveCurveToRelative(-0.05f, -0.26f, -0.15f, -0.36f);
        r12.lineToRelative(-2.18f, -2.18f);
        r12.curveToRelative(-0.14f, -0.14f, -0.36f, -0.19f, -0.55f, -0.11f);
        r12.curveToRelative(-0.19f, 0.08f, -0.31f, 0.26f, -0.31f, 0.46f);
        r12.verticalLineToRelative(3.15f);
        r12.lineToRelative(-1.95f, -1.95f);
        r12.curveToRelative(-0.2f, -0.2f, -0.52f, -0.2f, -0.71f, 0.0f);
        r12.curveToRelative(-0.2f, 0.2f, -0.2f, 0.52f, 0.0f, 0.71f);
        r12.lineToRelative(2.45f, 2.46f);
        r12.close();
        r12.moveTo(18.01f, 2.86f);
        r12.lineToRelative(0.96f, 0.96f);
        r12.lineToRelative(-0.96f, 0.96f);
        r12.lineTo(18.01f, 2.86f);
        r12.close();
        r12.moveTo(18.01f, 7.23f);
        r12.lineToRelative(0.96f, 0.96f);
        r12.lineToRelative(-0.96f, 0.96f);
        r12.lineTo(18.01f, 7.23f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phoneBluetoothSpeaker = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
