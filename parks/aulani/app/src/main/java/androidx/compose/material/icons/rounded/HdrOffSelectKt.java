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

/* JADX INFO: compiled from: HdrOffSelect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrOffSelect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrOffSelect", "Landroidx/compose/material/icons/Icons$Rounded;", "getHdrOffSelect", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrOffSelectKt {
    private static ImageVector _hdrOffSelect;

    static {
    }

    public static final ImageVector getHdrOffSelect(Icons.Rounded r19) {
        ImageVector r0 = _hdrOffSelect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.HdrOffSelect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 18.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        r12.horizontalLineTo(14.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.31f);
        r12.curveToRelative(0.0f, 0.38f, 0.31f, 0.69f, 0.69f, 0.69f);
        r12.horizontalLineToRelative(0.11f);
        r12.curveToRelative(0.38f, 0.0f, 0.69f, -0.31f, 0.69f, -0.69f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(1.1f);
        r12.lineToRelative(0.72f, 1.59f);
        r12.curveToRelative(0.11f, 0.25f, 0.36f, 0.41f, 0.63f, 0.41f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.5f, 0.0f, 0.83f, -0.51f, 0.64f, -0.97f);
        r12.lineTo(17.1f, 19.9f);
        r12.curveTo(17.6f, 19.6f, 18.0f, 19.1f, 18.0f, 18.5f);
        r12.close();
        r12.moveTo(16.5f, 18.5f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(18.5f);
        r12.close();
        r12.moveTo(3.5f, 18.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-1.25f);
        r12.curveTo(1.5f, 16.34f, 1.16f, 16.0f, 0.75f, 16.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(0.34f, 16.0f, 0.0f, 16.34f, 0.0f, 16.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveTo(0.0f, 21.66f, 0.34f, 22.0f, 0.75f, 22.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        r12.verticalLineTo(19.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.75f);
        r12.curveTo(3.5f, 21.66f, 3.84f, 22.0f, 4.25f, 22.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(4.66f, 22.0f, 5.0f, 21.66f, 5.0f, 21.25f);
        r12.verticalLineToRelative(-4.5f);
        r12.curveTo(5.0f, 16.34f, 4.66f, 16.0f, 4.25f, 16.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(10.0f, 16.0f);
        r12.horizontalLineTo(7.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveToRelative(0.82f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(11.5f, 16.67f, 10.82f, 16.0f, 10.0f, 16.0f);
        r12.close();
        r12.moveTo(10.0f, 20.5f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(20.5f);
        r12.close();
        r12.moveTo(23.25f, 20.0f);
        r12.horizontalLineTo(22.0f);
        r12.verticalLineToRelative(1.25f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineToRelative(-1.25f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.horizontalLineToRelative(1.25f);
        r12.verticalLineToRelative(-1.25f);
        r12.curveToRelative(0.0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.verticalLineToRelative(1.25f);
        r12.horizontalLineToRelative(1.25f);
        r12.curveToRelative(0.41f, 0.0f, 0.75f, 0.34f, 0.75f, 0.75f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(24.0f, 19.66f, 23.66f, 20.0f, 23.25f, 20.0f);
        r12.close();
        r12.moveTo(10.98f, 4.15f);
        r12.lineTo(9.42f, 2.59f);
        r12.curveToRelative(5.1f, -2.42f, 10.41f, 2.89f, 7.99f, 7.99f);
        r12.lineToRelative(-1.56f, -1.56f);
        r12.curveTo(16.66f, 6.06f, 13.94f, 3.34f, 10.98f, 4.15f);
        r12.close();
        r12.moveTo(5.63f, 3.05f);
        r12.lineTo(5.63f, 3.05f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.96f, 0.96f);
        r12.curveToRelative(-2.42f, 5.1f, 2.88f, 10.41f, 7.99f, 7.99f);
        r12.lineToRelative(0.95f, 0.95f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-9.9f, -9.91f);
        r12.curveTo(6.66f, 2.66f, 6.02f, 2.66f, 5.63f, 3.05f);
        r12.close();
        r12.moveTo(8.15f, 6.98f);
        r12.lineToRelative(4.87f, 4.87f);
        r12.curveTo(10.06f, 12.66f, 7.34f, 9.94f, 8.15f, 6.98f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrOffSelect = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
