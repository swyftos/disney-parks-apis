package androidx.compose.material.icons.filled;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BakeryDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bakeryDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BakeryDining", "Landroidx/compose/material/icons/Icons$Filled;", "getBakeryDining", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BakeryDiningKt {
    private static ImageVector _bakeryDining;

    static {
    }

    public static final ImageVector getBakeryDining(Icons.Filled r19) {
        ImageVector r0 = _bakeryDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.BakeryDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.28f, 16.34f);
        r12.curveTo(18.07f, 15.45f, 17.46f, 15.0f, 17.46f, 15.0f);
        r12.reflectiveCurveToRelative(0.32f, -0.59f, 0.96f, -1.78f);
        r12.curveToRelative(0.38f, -0.59f, 1.22f, -0.59f, 1.6f, 0.0f);
        r12.lineToRelative(0.81f, 1.26f);
        r12.curveToRelative(0.19f, 0.3f, 0.21f, 0.68f, 0.06f, 1.0f);
        r12.lineToRelative(-0.22f, 0.47f);
        r12.curveTo(20.42f, 16.49f, 19.76f, 16.67f, 19.28f, 16.34f);
        r12.close();
        r12.moveTo(4.72f, 16.34f);
        r12.curveToRelative(-0.48f, 0.33f, -1.13f, 0.15f, -1.39f, -0.38f);
        r12.lineTo(3.1f, 15.49f);
        r12.curveToRelative(-0.15f, -0.32f, -0.13f, -0.7f, 0.06f, -1.0f);
        r12.lineToRelative(0.81f, -1.26f);
        r12.curveToRelative(0.38f, -0.59f, 1.22f, -0.59f, 1.6f, 0.0f);
        r12.curveTo(6.22f, 14.41f, 6.54f, 15.0f, 6.54f, 15.0f);
        r12.reflectiveCurveTo(5.93f, 15.45f, 4.72f, 16.34f);
        r12.close();
        r12.moveTo(15.36f, 9.37f);
        r12.curveToRelative(0.09f, -0.68f, 0.73f, -1.06f, 1.27f, -0.75f);
        r12.lineToRelative(1.59f, 0.9f);
        r12.curveToRelative(0.46f, 0.26f, 0.63f, 0.91f, 0.36f, 1.41f);
        r12.lineTo(16.5f, 15.0f);
        r12.horizontalLineToRelative(-1.8f);
        r12.lineTo(15.36f, 9.37f);
        r12.close();
        r12.moveTo(8.63f, 9.37f);
        r12.lineTo(9.3f, 15.0f);
        r12.horizontalLineTo(7.5f);
        r12.lineToRelative(-2.09f, -4.08f);
        r12.curveToRelative(-0.27f, -0.5f, -0.1f, -1.15f, 0.36f, -1.41f);
        r12.lineToRelative(1.59f, -0.9f);
        r12.curveTo(7.89f, 8.31f, 8.54f, 8.69f, 8.63f, 9.37f);
        r12.close();
        r12.moveTo(13.8f, 15.0f);
        r12.horizontalLineToRelative(-3.6f);
        r12.lineTo(9.46f, 8.12f);
        r12.curveTo(9.39f, 7.53f, 9.81f, 7.0f, 10.34f, 7.0f);
        r12.horizontalLineToRelative(3.3f);
        r12.curveToRelative(0.53f, 0.0f, 0.94f, 0.53f, 0.88f, 1.12f);
        r12.lineTo(13.8f, 15.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bakeryDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
