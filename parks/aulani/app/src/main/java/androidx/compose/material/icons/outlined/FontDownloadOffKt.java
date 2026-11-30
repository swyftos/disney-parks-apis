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

/* JADX INFO: compiled from: FontDownloadOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fontDownloadOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FontDownloadOff", "Landroidx/compose/material/icons/Icons$Outlined;", "getFontDownloadOff", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontDownloadOffKt {
    private static ImageVector _fontDownloadOff;

    static {
    }

    public static final ImageVector getFontDownloadOff(Icons.Outlined r19) {
        ImageVector r0 = _fontDownloadOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FontDownloadOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(4.83f, 2.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(15.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(6.83f);
        r12.lineTo(4.83f, 2.0f);
        r12.close();
        r12.moveTo(10.92f, 6.0f);
        r12.lineToRelative(-0.57f, 1.52f);
        r12.lineToRelative(1.36f, 1.36f);
        r12.lineToRelative(0.23f, -0.66f);
        r12.horizontalLineToRelative(0.1f);
        r12.lineToRelative(0.54f, 1.52f);
        r12.lineToRelative(3.04f, 3.04f);
        r12.lineTo(13.07f, 6.0f);
        r12.horizontalLineTo(10.92f);
        r12.close();
        r12.moveTo(20.49f, 23.31f);
        r12.lineTo(19.17f, 22.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(4.83f);
        r12.lineTo(0.69f, 3.51f);
        r12.lineTo(2.1f, 2.1f);
        r12.lineToRelative(19.8f, 19.8f);
        r12.lineTo(20.49f, 23.31f);
        r12.close();
        r12.moveTo(17.17f, 20.0f);
        r12.lineToRelative(-5.07f, -5.07f);
        r12.horizontalLineTo(9.58f);
        r12.lineTo(8.49f, 18.0f);
        r12.horizontalLineTo(6.41f);
        r12.lineToRelative(2.39f, -6.37f);
        r12.lineTo(4.0f, 6.83f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineTo(17.17f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fontDownloadOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
