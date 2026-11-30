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

/* JADX INFO: compiled from: FontDownloadOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fontDownloadOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FontDownloadOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getFontDownloadOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontDownloadOffKt {
    private static ImageVector _fontDownloadOff;

    static {
    }

    public static final ImageVector getFontDownloadOff(Icons.Rounded r19) {
        ImageVector r0 = _fontDownloadOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FontDownloadOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.58f, 9.75f);
        r12.lineToRelative(-0.87f, -0.87f);
        r12.lineToRelative(0.23f, -0.66f);
        r12.horizontalLineToRelative(0.1f);
        r12.lineTo(12.58f, 9.75f);
        r12.close();
        r12.moveTo(10.35f, 7.52f);
        r12.lineTo(10.55f, 7.0f);
        r12.curveToRelative(0.23f, -0.6f, 0.8f, -1.0f, 1.45f, -1.0f);
        r12.reflectiveCurveToRelative(1.22f, 0.4f, 1.45f, 1.0f);
        r12.lineToRelative(2.17f, 5.79f);
        r12.lineTo(22.0f, 19.17f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(4.83f);
        r12.lineTo(10.35f, 7.52f);
        r12.close();
        r12.moveTo(21.19f, 22.61f);
        r12.lineTo(21.19f, 22.61f);
        r12.curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        r12.lineTo(19.17f, 22.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(4.83f);
        r12.lineTo(1.39f, 4.22f);
        r12.curveTo(1.0f, 3.83f, 1.0f, 3.2f, 1.39f, 2.81f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.curveTo(21.58f, 21.58f, 21.58f, 22.22f, 21.19f, 22.61f);
        r12.close();
        r12.moveTo(12.1f, 14.93f);
        r12.lineToRelative(-3.3f, -3.3f);
        r12.lineTo(6.9f, 16.7f);
        r12.curveTo(6.67f, 17.33f, 7.13f, 18.0f, 7.8f, 18.0f);
        r12.horizontalLineToRelative(0.01f);
        r12.curveToRelative(0.41f, 0.0f, 0.77f, -0.26f, 0.9f, -0.64f);
        r12.lineToRelative(0.86f, -2.43f);
        r12.horizontalLineTo(12.1f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fontDownloadOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
