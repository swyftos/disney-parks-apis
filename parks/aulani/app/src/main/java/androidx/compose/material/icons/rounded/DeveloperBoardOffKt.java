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

/* JADX INFO: compiled from: DeveloperBoardOff.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_developerBoardOff", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DeveloperBoardOff", "Landroidx/compose/material/icons/Icons$Rounded;", "getDeveloperBoardOff", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DeveloperBoardOffKt {
    private static ImageVector _developerBoardOff;

    static {
    }

    public static final ImageVector getDeveloperBoardOff(Icons.Rounded r19) {
        ImageVector r0 = _developerBoardOff;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DeveloperBoardOff", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.83f, 5.0f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineToRelative(10.17f);
        r12.lineTo(19.83f, 17.0f);
        r12.horizontalLineTo(21.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(5.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(5.83f);
        r12.lineTo(7.83f, 5.0f);
        r12.close();
        r12.moveTo(15.0f, 10.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.06f, 0.0f, -0.13f, -0.01f, -0.19f, -0.02f);
        r12.lineToRelative(-0.79f, -0.79f);
        r12.curveTo(12.01f, 9.13f, 12.0f, 9.06f, 12.0f, 9.0f);
        r12.verticalLineTo(8.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(16.0f, 9.55f, 15.55f, 10.0f, 15.0f, 10.0f);
        r12.close();
        r12.moveTo(11.0f, 8.0f);
        r12.verticalLineToRelative(0.17f);
        r12.lineTo(9.83f, 7.0f);
        r12.horizontalLineTo(10.0f);
        r12.curveTo(10.55f, 7.0f, 11.0f, 7.45f, 11.0f, 8.0f);
        r12.close();
        r12.moveTo(16.0f, 12.0f);
        r12.verticalLineToRelative(1.17f);
        r12.lineTo(13.83f, 11.0f);
        r12.horizontalLineTo(15.0f);
        r12.curveTo(15.55f, 11.0f, 16.0f, 11.45f, 16.0f, 12.0f);
        r12.close();
        r12.moveTo(1.39f, 2.81f);
        r12.lineTo(1.39f, 2.81f);
        r12.curveTo(1.0f, 3.2f, 1.0f, 3.83f, 1.39f, 4.22f);
        r12.lineToRelative(0.61f, 0.61f);
        r12.curveTo(2.0f, 4.89f, 2.0f, 4.94f, 2.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(14.0f);
        r12.curveToRelative(0.06f, 0.0f, 0.11f, 0.0f, 0.16f, -0.01f);
        r12.lineToRelative(1.61f, 1.61f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineTo(2.81f, 2.81f);
        r12.curveTo(2.42f, 2.42f, 1.78f, 2.42f, 1.39f, 2.81f);
        r12.close();
        r12.moveTo(4.0f, 19.0f);
        r12.verticalLineTo(6.83f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(11.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(2.17f);
        r12.lineToRelative(1.02f, 1.02f);
        r12.curveTo(10.13f, 13.01f, 10.06f, 13.0f, 10.0f, 13.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.06f, -0.01f, -0.13f, -0.02f, -0.19f);
        r12.lineTo(12.0f, 14.83f);
        r12.verticalLineToRelative(0.46f);
        r12.verticalLineTo(16.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(0.38f);
        r12.horizontalLineToRelative(0.8f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _developerBoardOff = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
