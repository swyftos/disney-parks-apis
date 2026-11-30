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

/* JADX INFO: compiled from: MicExternalOn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_micExternalOn", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MicExternalOn", "Landroidx/compose/material/icons/Icons$Rounded;", "getMicExternalOn", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MicExternalOnKt {
    private static ImageVector _micExternalOn;

    static {
    }

    public static final ImageVector getMicExternalOn(Icons.Rounded r19) {
        ImageVector r0 = _micExternalOn;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MicExternalOn", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.22f, 7.0f);
        r12.horizontalLineTo(4.78f);
        r12.curveTo(4.3f, 6.47f, 4.0f, 5.77f, 4.0f, 5.0f);
        r12.curveToRelative(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(3.0f, 1.34f, 3.0f, 3.0f);
        r12.curveTo(10.0f, 5.77f, 9.7f, 6.47f, 9.22f, 7.0f);
        r12.close();
        r12.moveTo(16.24f, 2.01f);
        r12.curveTo(18.32f, 2.13f, 20.0f, 4.08f, 20.0f, 6.16f);
        r12.lineTo(20.0f, 21.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.lineToRelative(0.0f, -14.91f);
        r12.curveToRelative(0.0f, -0.96f, -0.64f, -1.86f, -1.58f, -2.05f);
        r12.curveTo(15.14f, 3.78f, 14.0f, 4.76f, 14.0f, 6.0f);
        r12.lineToRelative(0.0f, 11.84f);
        r12.curveToRelative(0.0f, 2.08f, -1.68f, 4.03f, -3.76f, 4.15f);
        r12.curveTo(7.92f, 22.13f, 6.0f, 20.29f, 6.0f, 18.0f);
        r12.horizontalLineTo(5.45f);
        r12.curveToRelative(-0.26f, 0.0f, -0.47f, -0.19f, -0.5f, -0.45f);
        r12.lineTo(4.11f, 9.1f);
        r12.curveTo(4.05f, 8.51f, 4.51f, 8.0f, 5.1f, 8.0f);
        r12.horizontalLineTo(8.9f);
        r12.curveToRelative(0.59f, 0.0f, 1.05f, 0.51f, 1.0f, 1.1f);
        r12.lineToRelative(-0.85f, 8.45f);
        r12.curveTo(9.02f, 17.81f, 8.8f, 18.0f, 8.55f, 18.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveToRelative(0.0f, 1.24f, 1.14f, 2.22f, 2.42f, 1.96f);
        r12.curveToRelative(0.94f, -0.19f, 1.58f, -1.09f, 1.58f, -2.05f);
        r12.lineTo(12.0f, 6.0f);
        r12.curveTo(12.0f, 3.71f, 13.92f, 1.87f, 16.24f, 2.01f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _micExternalOn = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
