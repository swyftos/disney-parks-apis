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

/* JADX INFO: compiled from: OpenInNewOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_openInNewOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "OpenInNewOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getOpenInNewOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OpenInNewOffKt {
    private static ImageVector _openInNewOff;

    static {
    }

    public static final ImageVector getOpenInNewOff(Icons.Rounded r19) {
        ImageVector r0 = _openInNewOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.OpenInNewOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.79f, 5.8f);
        r12.lineToRelative(-1.94f, -1.94f);
        r12.curveTo(14.54f, 3.54f, 14.76f, 3.0f, 15.21f, 3.0f);
        r12.horizontalLineToRelative(5.29f);
        r12.curveTo(20.78f, 3.0f, 21.0f, 3.22f, 21.0f, 3.5f);
        r12.verticalLineToRelative(5.29f);
        r12.curveToRelative(0.0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f);
        r12.lineTo(18.21f, 7.2f);
        r12.lineToRelative(-4.09f, 4.09f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineTo(16.79f, 5.8f);
        r12.close();
        r12.moveTo(19.0f, 13.0f);
        r12.verticalLineToRelative(3.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(13.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveTo(19.45f, 12.0f, 19.0f, 12.45f, 19.0f, 13.0f);
        r12.close();
        r12.moveTo(19.07f, 21.9f);
        r12.lineToRelative(-0.9f, -0.9f);
        r12.horizontalLineTo(5.0f);
        r12.curveToRelative(-1.11f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(5.83f);
        r12.lineToRelative(-0.9f, -0.9f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(16.97f, 16.97f);
        r12.curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(20.09f, 22.29f, 19.46f, 22.29f, 19.07f, 21.9f);
        r12.close();
        r12.moveTo(16.17f, 19.0f);
        r12.lineToRelative(-4.88f, -4.88f);
        r12.lineTo(10.41f, 15.0f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(0.88f, -0.88f);
        r12.lineTo(5.0f, 7.83f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(16.17f);
        r12.close();
        r12.moveTo(7.83f, 5.0f);
        r12.horizontalLineTo(11.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(5.83f);
        r12.lineTo(7.83f, 5.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _openInNewOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
