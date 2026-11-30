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

/* JADX INFO: compiled from: HdrOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getHdrOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrOffKt {
    private static ImageVector _hdrOff;

    static {
    }

    public static final ImageVector getHdrOff(Icons.Rounded r19) {
        ImageVector r0 = _hdrOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HdrOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.5f, 14.25f);
        r12.lineTo(17.5f, 13.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.72f, 1.59f);
        r12.curveToRelative(0.11f, 0.25f, 0.36f, 0.41f, 0.63f, 0.41f);
        r12.curveToRelative(0.5f, 0.0f, 0.83f, -0.51f, 0.64f, -0.96f);
        r12.lineToRelative(-0.49f, -1.14f);
        r12.curveToRelative(0.5f, -0.3f, 0.9f, -0.8f, 0.9f, -1.4f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.lineTo(17.0f, 9.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(3.9f);
        r12.lineToRelative(1.04f, 1.04f);
        r12.curveToRelative(0.27f, -0.11f, 0.46f, -0.38f, 0.46f, -0.69f);
        r12.close();
        r12.moveTo(17.5f, 10.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.close();
        r12.moveTo(13.0f, 10.5f);
        r12.verticalLineToRelative(0.4f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.verticalLineToRelative(-1.9f);
        r12.curveToRelative(0.0f, -0.82f, -0.68f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineToRelative(-1.9f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.horizontalLineToRelative(0.4f);
        r12.close();
        r12.moveTo(21.03f, 21.03f);
        r12.lineToRelative(-18.0f, -18.0f);
        r12.curveToRelative(-0.29f, -0.29f, -0.76f, -0.29f, -1.05f, 0.0f);
        r12.curveToRelative(-0.29f, 0.29f, -0.29f, 0.76f, 0.0f, 1.05f);
        r12.lineToRelative(4.98f, 4.98f);
        r12.curveToRelative(-0.27f, 0.11f, -0.46f, 0.38f, -0.46f, 0.69f);
        r12.lineTo(6.5f, 11.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineTo(4.5f, 9.75f);
        r12.curveToRelative(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(3.0f, 9.34f, 3.0f, 9.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.lineTo(4.5f, 12.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.75f);
        r12.curveToRelative(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        r12.reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f);
        r12.lineTo(8.0f, 10.1f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.verticalLineToRelative(2.9f);
        r12.curveToRelative(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r12.horizontalLineToRelative(2.5f);
        r12.curveToRelative(0.12f, 0.0f, 0.24f, -0.01f, 0.36f, -0.04f);
        r12.lineToRelative(7.11f, 7.11f);
        r12.curveToRelative(0.29f, 0.29f, 0.76f, 0.29f, 1.05f, 0.0f);
        r12.curveToRelative(0.29f, -0.28f, 0.29f, -0.75f, 0.01f, -1.04f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
