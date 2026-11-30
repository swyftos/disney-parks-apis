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

/* JADX INFO: compiled from: VideoStable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_videoStable", "Landroidx/compose/ui/graphics/vector/ImageVector;", "VideoStable", "Landroidx/compose/material/icons/Icons$Rounded;", "getVideoStable", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VideoStableKt {
    private static ImageVector _videoStable;

    static {
    }

    public static final ImageVector getVideoStable(Icons.Rounded r19) {
        ImageVector r0 = _videoStable;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.VideoStable", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.96f, 4.01f);
        r12.horizontalLineToRelative(-16.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-12.0f);
        r12.curveTo(21.96f, 4.91f, 21.06f, 4.01f, 19.96f, 4.01f);
        r12.close();
        r12.moveTo(20.0f, 6.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.42f, 9.01f);
        r15.lineTo(7.92f, 6.18f);
        r15.curveTo(7.39f, 6.04f, 6.84f, 6.35f, 6.7f, 6.88f);
        r15.lineToRelative(-1.85f, 6.87f);
        r15.curveToRelative(-0.14f, 0.53f, 0.17f, 1.08f, 0.71f, 1.23f);
        r15.lineToRelative(10.5f, 2.83f);
        r15.curveToRelative(0.53f, 0.14f, 1.08f, -0.17f, 1.23f, -0.71f);
        r15.lineToRelative(1.85f, -6.87f);
        r15.curveTo(19.27f, 9.7f, 18.95f, 9.15f, 18.42f, 9.01f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _videoStable = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
