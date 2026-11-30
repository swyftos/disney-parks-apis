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

/* JADX INFO: compiled from: DialerSip.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dialerSip", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DialerSip", "Landroidx/compose/material/icons/Icons$Rounded;", "getDialerSip", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DialerSipKt {
    private static ImageVector _dialerSip;

    static {
    }

    public static final ImageVector getDialerSip(Icons.Rounded r19) {
        ImageVector r0 = _dialerSip;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DialerSip", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.5f, 8.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r12.close();
        r12.moveTo(12.5f, 7.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f);
        r12.horizontalLineToRelative(1.95f);
        r12.curveToRelative(0.3f, 0.0f, 0.55f, -0.25f, 0.55f, -0.55f);
        r12.verticalLineToRelative(-1.9f);
        r12.curveToRelative(0.0f, -0.3f, -0.25f, -0.55f, -0.55f, -0.55f);
        r12.lineTo(13.0f, 5.0f);
        r12.lineTo(13.0f, 4.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f);
        r12.horizontalLineToRelative(-1.95f);
        r12.curveToRelative(-0.3f, 0.0f, -0.55f, 0.25f, -0.55f, 0.55f);
        r12.verticalLineToRelative(1.89f);
        r12.curveToRelative(0.0f, 0.31f, 0.25f, 0.56f, 0.55f, 0.56f);
        r12.lineTo(14.0f, 6.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-1.5f);
        r12.close();
        r12.moveTo(20.45f, 3.0f);
        r12.horizontalLineToRelative(-1.89f);
        r12.curveToRelative(-0.31f, 0.0f, -0.56f, 0.25f, -0.56f, 0.55f);
        r12.lineTo(18.0f, 7.5f);
        r12.curveToRelative(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r12.reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f);
        r12.lineTo(19.0f, 6.0f);
        r12.horizontalLineToRelative(1.45f);
        r12.curveToRelative(0.3f, 0.0f, 0.55f, -0.25f, 0.55f, -0.55f);
        r12.verticalLineToRelative(-1.9f);
        r12.curveToRelative(0.0f, -0.3f, -0.25f, -0.55f, -0.55f, -0.55f);
        r12.close();
        r12.moveTo(20.0f, 5.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.lineTo(19.0f, 4.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.close();
        r12.moveTo(19.21f, 15.27f);
        r12.lineToRelative(-2.54f, -0.29f);
        r12.curveToRelative(-0.61f, -0.07f, -1.21f, 0.14f, -1.64f, 0.57f);
        r12.lineToRelative(-1.84f, 1.84f);
        r12.curveToRelative(-2.83f, -1.44f, -5.15f, -3.75f, -6.59f, -6.59f);
        r12.lineToRelative(1.85f, -1.85f);
        r12.curveToRelative(0.43f, -0.43f, 0.64f, -1.04f, 0.57f, -1.64f);
        r12.lineToRelative(-0.29f, -2.52f);
        r12.curveToRelative(-0.11f, -1.01f, -0.97f, -1.78f, -1.98f, -1.78f);
        r12.lineTo(5.02f, 3.01f);
        r12.curveToRelative(-1.13f, 0.0f, -2.07f, 0.94f, -2.0f, 2.07f);
        r12.curveToRelative(0.53f, 8.54f, 7.36f, 15.36f, 15.89f, 15.89f);
        r12.curveToRelative(1.13f, 0.07f, 2.07f, -0.87f, 2.07f, -2.0f);
        r12.verticalLineToRelative(-1.73f);
        r12.curveToRelative(0.01f, -1.0f, -0.76f, -1.86f, -1.77f, -1.97f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dialerSip = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
