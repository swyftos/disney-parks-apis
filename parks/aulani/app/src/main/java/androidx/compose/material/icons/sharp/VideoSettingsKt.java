package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: VideoSettings.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_videoSettings", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VideoSettings", "Landroidx/compose/material/icons/Icons$Sharp;", "getVideoSettings", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VideoSettingsKt {
    private static ImageVector _videoSettings;

    static {
    }

    public static final ImageVector getVideoSettings(Icons.Sharp r19) {
        ImageVector r0 = _videoSettings;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.VideoSettings", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(3.0f, 6.0f);
        r2.lineToRelative(18.0f, 0.0f);
        r2.lineToRelative(0.0f, 5.0f);
        r2.lineToRelative(2.0f, 0.0f);
        r2.lineToRelative(0.0f, -7.0f);
        r2.lineToRelative(-22.0f, 0.0f);
        r2.lineToRelative(0.0f, 16.0f);
        r2.lineToRelative(11.0f, 0.0f);
        r2.lineToRelative(0.0f, -2.0f);
        r2.lineToRelative(-9.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(15.0f, 12.0f);
        r7.lineToRelative(-6.0f, -4.0f);
        r7.lineToRelative(0.0f, 8.0f);
        r7.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r8 = VectorKt.getDefaultFillType();
        Brush r9 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r14 = StrokeCap.Companion.getButt-KaPHkGw();
        int r15 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r16 = new PathBuilder();
        r16.moveTo(22.72f, 17.57f);
        r16.lineToRelative(1.23f, -0.98f);
        r16.lineToRelative(-1.25f, -2.17f);
        r16.lineTo(21.23f, 15.0f);
        r16.curveToRelative(-0.23f, -0.17f, -0.48f, -0.31f, -0.75f, -0.42f);
        r16.lineTo(20.25f, 13.0f);
        r16.horizontalLineToRelative(-2.5f);
        r16.lineToRelative(-0.24f, 1.58f);
        r16.curveToRelative(-0.26f, 0.11f, -0.51f, 0.26f, -0.74f, 0.42f);
        r16.lineToRelative(-1.48f, -0.58f);
        r16.lineToRelative(-1.25f, 2.17f);
        r16.lineToRelative(1.24f, 0.99f);
        r16.curveToRelative(-0.03f, 0.29f, -0.04f, 0.58f, -0.01f, 0.86f);
        r16.lineToRelative(-1.23f, 0.98f);
        r16.lineToRelative(1.25f, 2.17f);
        r16.lineTo(16.77f, 21.0f);
        r16.curveToRelative(0.23f, 0.17f, 0.48f, 0.31f, 0.75f, 0.42f);
        r16.lineTo(17.75f, 23.0f);
        r16.horizontalLineToRelative(2.5f);
        r16.lineToRelative(0.24f, -1.58f);
        r16.curveToRelative(0.26f, -0.11f, 0.51f, -0.26f, 0.74f, -0.42f);
        r16.lineToRelative(1.48f, 0.58f);
        r16.lineToRelative(1.25f, -2.17f);
        r16.lineToRelative(-1.24f, -0.99f);
        r16.curveTo(22.75f, 18.14f, 22.75f, 17.85f, 22.72f, 17.57f);
        r16.close();
        r16.moveTo(19.0f, 19.5f);
        r16.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r16.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r16.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r16.reflectiveCurveTo(19.83f, 19.5f, 19.0f, 19.5f);
        r16.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r16.getNodes(), r8, "", r9, 1.0f, null, 1.0f, 1.0f, r14, r15, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _videoSettings = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
