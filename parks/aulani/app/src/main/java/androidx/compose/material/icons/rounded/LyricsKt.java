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

/* JADX INFO: compiled from: Lyrics.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_lyrics", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Lyrics", "Landroidx/compose/material/icons/Icons$Rounded;", "getLyrics", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LyricsKt {
    private static ImageVector _lyrics;

    static {
    }

    public static final ImageVector getLyrics(Icons.Rounded r19) {
        ImageVector r0 = _lyrics;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Lyrics", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 9.0f);
        r12.curveToRelative(0.0f, -2.04f, 1.24f, -3.79f, 3.0f, -4.57f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 2.0f, 2.01f, 2.9f, 2.01f, 4.0f);
        r12.lineTo(2.0f, 22.0f);
        r12.lineToRelative(4.0f, -4.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-2.42f);
        r12.curveTo(15.24f, 12.8f, 14.0f, 11.05f, 14.0f, 9.0f);
        r12.close();
        r12.moveTo(10.0f, 14.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(13.0f, 11.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineTo(11.0f);
        r12.close();
        r12.moveTo(13.0f, 8.0f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(7.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.0f, 6.18f);
        r15.curveTo(19.69f, 6.07f, 19.35f, 6.0f, 19.0f, 6.0f);
        r15.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r15.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r15.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r15.verticalLineTo(3.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(1.0f);
        r15.horizontalLineToRelative(-4.0f);
        r15.verticalLineTo(6.18f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _lyrics = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
