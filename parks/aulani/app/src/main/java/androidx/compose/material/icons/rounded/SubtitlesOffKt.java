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

/* JADX INFO: compiled from: SubtitlesOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_subtitlesOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SubtitlesOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getSubtitlesOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SubtitlesOffKt {
    private static ImageVector _subtitlesOff;

    static {
    }

    public static final ImageVector getSubtitlesOff(Icons.Rounded r19) {
        ImageVector r0 = _subtitlesOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SubtitlesOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 4.0f);
        r12.horizontalLineTo(6.83f);
        r12.lineToRelative(8.0f, 8.0f);
        r12.horizontalLineTo(19.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-2.17f);
        r12.lineToRelative(4.93f, 4.93f);
        r12.curveTo(21.91f, 18.65f, 22.0f, 18.34f, 22.0f, 18.0f);
        r12.verticalLineTo(6.0f);
        r12.curveTo(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.0f, 20.0f);
        r15.lineToRelative(-6.0f, -6.0f);
        r15.lineToRelative(-1.71f, -1.71f);
        r15.lineTo(12.0f, 12.0f);
        r15.lineTo(3.16f, 3.16f);
        r15.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r15.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r15.lineToRelative(0.49f, 0.49f);
        r15.curveTo(2.09f, 5.35f, 2.0f, 5.66f, 2.0f, 6.0f);
        r15.verticalLineToRelative(12.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(13.17f);
        r15.lineToRelative(2.25f, 2.25f);
        r15.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r15.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r15.lineTo(20.0f, 20.0f);
        r15.close();
        r15.moveTo(8.0f, 13.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.horizontalLineTo(5.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.curveTo(7.55f, 12.0f, 8.0f, 12.45f, 8.0f, 13.0f);
        r15.close();
        r15.moveTo(14.0f, 17.0f);
        r15.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r15.horizontalLineTo(5.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r15.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.curveToRelative(0.08f, 0.0f, 0.14f, 0.03f, 0.21f, 0.04f);
        r15.lineToRelative(0.74f, 0.74f);
        r15.curveTo(13.97f, 16.86f, 14.0f, 16.92f, 14.0f, 17.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _subtitlesOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
