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

/* JADX INFO: compiled from: HistoryToggleOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_historyToggleOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HistoryToggleOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getHistoryToggleOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HistoryToggleOffKt {
    private static ImageVector _historyToggleOff;

    static {
    }

    public static final ImageVector getHistoryToggleOff(Icons.Rounded r19) {
        ImageVector r0 = _historyToggleOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HistoryToggleOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(15.1f, 19.37f);
        r12.lineToRelative(1.0f, 1.74f);
        r12.curveToRelative(-0.96f, 0.44f, -2.01f, 0.73f, -3.1f, 0.84f);
        r12.verticalLineToRelative(-2.02f);
        r12.curveTo(13.74f, 19.84f, 14.44f, 19.65f, 15.1f, 19.37f);
        r12.close();
        r12.moveTo(4.07f, 13.0f);
        r12.horizontalLineTo(2.05f);
        r12.curveToRelative(0.11f, 1.1f, 0.4f, 2.14f, 0.84f, 3.1f);
        r12.lineToRelative(1.74f, -1.0f);
        r12.curveTo(4.35f, 14.44f, 4.16f, 13.74f, 4.07f, 13.0f);
        r12.close();
        r12.moveTo(15.1f, 4.63f);
        r12.lineToRelative(1.0f, -1.74f);
        r12.curveTo(15.14f, 2.45f, 14.1f, 2.16f, 13.0f, 2.05f);
        r12.verticalLineToRelative(2.02f);
        r12.curveTo(13.74f, 4.16f, 14.44f, 4.35f, 15.1f, 4.63f);
        r12.close();
        r12.moveTo(19.93f, 11.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveToRelative(-0.11f, -1.1f, -0.4f, -2.14f, -0.84f, -3.1f);
        r12.lineToRelative(-1.74f, 1.0f);
        r12.curveTo(19.65f, 9.56f, 19.84f, 10.26f, 19.93f, 11.0f);
        r12.close();
        r12.moveTo(8.9f, 19.37f);
        r12.lineToRelative(-1.0f, 1.74f);
        r12.curveToRelative(0.96f, 0.44f, 2.01f, 0.73f, 3.1f, 0.84f);
        r12.verticalLineToRelative(-2.02f);
        r12.curveTo(10.26f, 19.84f, 9.56f, 19.65f, 8.9f, 19.37f);
        r12.close();
        r12.moveTo(11.0f, 4.07f);
        r12.verticalLineTo(2.05f);
        r12.curveToRelative(-1.1f, 0.11f, -2.14f, 0.4f, -3.1f, 0.84f);
        r12.lineToRelative(1.0f, 1.74f);
        r12.curveTo(9.56f, 4.35f, 10.26f, 4.16f, 11.0f, 4.07f);
        r12.close();
        r12.moveTo(18.36f, 7.17f);
        r12.lineToRelative(1.74f, -1.01f);
        r12.curveToRelative(-0.63f, -0.87f, -1.4f, -1.64f, -2.27f, -2.27f);
        r12.lineToRelative(-1.01f, 1.74f);
        r12.curveTo(17.41f, 6.08f, 17.92f, 6.59f, 18.36f, 7.17f);
        r12.close();
        r12.moveTo(4.63f, 8.9f);
        r12.lineToRelative(-1.74f, -1.0f);
        r12.curveTo(2.45f, 8.86f, 2.16f, 9.9f, 2.05f, 11.0f);
        r12.horizontalLineToRelative(2.02f);
        r12.curveTo(4.16f, 10.26f, 4.35f, 9.56f, 4.63f, 8.9f);
        r12.close();
        r12.moveTo(19.93f, 13.0f);
        r12.curveToRelative(-0.09f, 0.74f, -0.28f, 1.44f, -0.56f, 2.1f);
        r12.lineToRelative(1.74f, 1.0f);
        r12.curveToRelative(0.44f, -0.96f, 0.73f, -2.01f, 0.84f, -3.1f);
        r12.horizontalLineTo(19.93f);
        r12.close();
        r12.moveTo(16.83f, 18.36f);
        r12.lineToRelative(1.01f, 1.74f);
        r12.curveToRelative(0.87f, -0.63f, 1.64f, -1.4f, 2.27f, -2.27f);
        r12.lineToRelative(-1.74f, -1.01f);
        r12.curveTo(17.92f, 17.41f, 17.41f, 17.92f, 16.83f, 18.36f);
        r12.close();
        r12.moveTo(7.17f, 5.64f);
        r12.lineTo(6.17f, 3.89f);
        r12.curveTo(5.29f, 4.53f, 4.53f, 5.29f, 3.9f, 6.17f);
        r12.lineToRelative(1.74f, 1.01f);
        r12.curveTo(6.08f, 6.59f, 6.59f, 6.08f, 7.17f, 5.64f);
        r12.close();
        r12.moveTo(5.64f, 16.83f);
        r12.lineTo(3.9f, 17.83f);
        r12.curveToRelative(0.63f, 0.87f, 1.4f, 1.64f, 2.27f, 2.27f);
        r12.lineToRelative(1.01f, -1.74f);
        r12.curveTo(6.59f, 17.92f, 6.08f, 17.41f, 5.64f, 16.83f);
        r12.close();
        r12.moveTo(12.0f, 7.0f);
        r12.lineTo(12.0f, 7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(3.59f);
        r12.curveToRelative(0.0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f);
        r12.lineToRelative(3.0f, 3.0f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-3.0f, -3.0f);
        r12.verticalLineTo(8.0f);
        r12.curveTo(13.0f, 7.45f, 12.55f, 7.0f, 12.0f, 7.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _historyToggleOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
