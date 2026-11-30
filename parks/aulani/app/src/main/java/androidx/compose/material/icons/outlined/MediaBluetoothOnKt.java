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

/* JADX INFO: compiled from: MediaBluetoothOn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_mediaBluetoothOn", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MediaBluetoothOn", "Landroidx/compose/material/icons/Icons$Outlined;", "getMediaBluetoothOn", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MediaBluetoothOnKt {
    private static ImageVector _mediaBluetoothOn;

    static {
    }

    public static final ImageVector getMediaBluetoothOn(Icons.Outlined r19) {
        ImageVector r0 = _mediaBluetoothOn;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MediaBluetoothOn", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 3.0f);
        r12.lineToRelative(0.01f, 10.55f);
        r12.curveToRelative(-0.6f, -0.34f, -1.28f, -0.55f, -2.0f, -0.55f);
        r12.curveTo(4.79f, 13.0f, 3.0f, 14.79f, 3.0f, 17.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.01f, 4.0f);
        r12.reflectiveCurveTo(11.0f, 19.21f, 11.0f, 17.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(9.0f);
        r12.close();
        r12.moveTo(21.0f, 12.43f);
        r12.lineTo(17.57f, 9.0f);
        r12.horizontalLineToRelative(-0.6f);
        r12.verticalLineToRelative(4.55f);
        r12.lineToRelative(-2.75f, -2.75f);
        r12.lineToRelative(-0.85f, 0.85f);
        r12.lineTo(16.73f, 15.0f);
        r12.lineToRelative(-3.35f, 3.35f);
        r12.lineToRelative(0.85f, 0.85f);
        r12.lineToRelative(2.75f, -2.75f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(0.6f);
        r12.lineTo(21.0f, 17.57f);
        r12.lineTo(18.42f, 15.0f);
        r12.lineTo(21.0f, 12.43f);
        r12.close();
        r12.moveTo(18.17f, 11.3f);
        r12.lineToRelative(1.13f, 1.13f);
        r12.lineToRelative(-1.13f, 1.13f);
        r12.verticalLineTo(11.3f);
        r12.close();
        r12.moveTo(19.3f, 17.57f);
        r12.lineToRelative(-1.13f, 1.13f);
        r12.verticalLineToRelative(-2.26f);
        r12.lineTo(19.3f, 17.57f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _mediaBluetoothOn = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
