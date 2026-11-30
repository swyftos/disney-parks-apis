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

/* JADX INFO: compiled from: GeneratingTokens.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_generatingTokens", "Landroidx/compose/ui/graphics/vector/ImageVector;", "GeneratingTokens", "Landroidx/compose/material/icons/Icons$Rounded;", "getGeneratingTokens", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GeneratingTokensKt {
    private static ImageVector _generatingTokens;

    static {
    }

    public static final ImageVector getGeneratingTokens(Icons.Rounded r19) {
        ImageVector r0 = _generatingTokens;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.GeneratingTokens", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.0f, 4.0f);
        r12.curveToRelative(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        r12.curveToRelative(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        r12.reflectiveCurveToRelative(8.0f, -3.58f, 8.0f, -8.0f);
        r12.curveTo(17.0f, 7.58f, 13.42f, 4.0f, 9.0f, 4.0f);
        r12.close();
        r12.moveTo(9.0f, 15.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineTo(6.75f);
        r12.curveTo(6.34f, 10.5f, 6.0f, 10.16f, 6.0f, 9.75f);
        r12.reflectiveCurveTo(6.34f, 9.0f, 6.75f, 9.0f);
        r12.horizontalLineToRelative(4.5f);
        r12.curveTo(11.66f, 9.0f, 12.0f, 9.34f, 12.0f, 9.75f);
        r12.reflectiveCurveToRelative(-0.34f, 0.75f, -0.75f, 0.75f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveTo(10.0f, 15.05f, 9.55f, 15.5f, 9.0f, 15.5f);
        r12.close();
        r12.moveTo(20.25f, 3.75f);
        r12.lineTo(22.0f, 4.54f);
        r12.curveToRelative(0.39f, 0.18f, 0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(-1.75f, 0.79f);
        r12.lineTo(19.46f, 8.0f);
        r12.curveToRelative(-0.18f, 0.39f, -0.73f, 0.39f, -0.91f, 0.0f);
        r12.lineToRelative(-0.79f, -1.75f);
        r12.lineTo(16.0f, 5.46f);
        r12.curveToRelative(-0.39f, -0.18f, -0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(1.75f, -0.79f);
        r12.lineTo(18.54f, 2.0f);
        r12.curveToRelative(0.18f, -0.39f, 0.73f, -0.39f, 0.91f, 0.0f);
        r12.lineTo(20.25f, 3.75f);
        r12.close();
        r12.moveTo(20.25f, 17.75f);
        r12.lineTo(22.0f, 18.54f);
        r12.curveToRelative(0.39f, 0.18f, 0.39f, 0.73f, 0.0f, 0.91f);
        r12.lineToRelative(-1.75f, 0.79f);
        r12.lineTo(19.46f, 22.0f);
        r12.curveToRelative(-0.18f, 0.39f, -0.73f, 0.39f, -0.91f, 0.0f);
        r12.lineToRelative(-0.79f, -1.75f);
        r12.lineTo(16.0f, 19.46f);
        r12.curveToRelative(-0.39f, -0.18f, -0.39f, -0.73f, 0.0f, -0.91f);
        r12.lineToRelative(1.75f, -0.79f);
        r12.lineTo(18.54f, 16.0f);
        r12.curveToRelative(0.18f, -0.39f, 0.73f, -0.39f, 0.91f, 0.0f);
        r12.lineTo(20.25f, 17.75f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _generatingTokens = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
