package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: PanTool.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_panTool", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PanTool", "Landroidx/compose/material/icons/Icons$Filled;", "getPanTool", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PanToolKt {
    private static ImageVector _panTool;

    static {
    }

    public static final ImageVector getPanTool(Icons.Filled r19) {
        ImageVector r0 = _panTool;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.PanTool", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(23.0f, 5.5f);
        r12.verticalLineTo(20.0f);
        r12.curveToRelative(0.0f, 2.2f, -1.8f, 4.0f, -4.0f, 4.0f);
        r12.horizontalLineToRelative(-7.3f);
        r12.curveToRelative(-1.08f, 0.0f, -2.1f, -0.43f, -2.85f, -1.19f);
        r12.lineTo(1.0f, 14.83f);
        r12.curveToRelative(0.0f, 0.0f, 1.26f, -1.23f, 1.3f, -1.25f);
        r12.curveToRelative(0.22f, -0.19f, 0.49f, -0.29f, 0.79f, -0.29f);
        r12.curveToRelative(0.22f, 0.0f, 0.42f, 0.06f, 0.6f, 0.16f);
        r12.curveTo(3.73f, 13.46f, 8.0f, 15.91f, 8.0f, 15.91f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveTo(11.0f, 3.17f, 11.0f, 4.0f);
        r12.verticalLineToRelative(7.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(1.5f);
        r12.curveTo(12.0f, 0.67f, 12.67f, 0.0f, 13.5f, 0.0f);
        r12.reflectiveCurveTo(15.0f, 0.67f, 15.0f, 1.5f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(2.5f);
        r12.curveTo(16.0f, 1.67f, 16.67f, 1.0f, 17.5f, 1.0f);
        r12.reflectiveCurveTo(19.0f, 1.67f, 19.0f, 2.5f);
        r12.verticalLineTo(11.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineTo(5.5f);
        r12.curveTo(20.0f, 4.67f, 20.67f, 4.0f, 21.5f, 4.0f);
        r12.reflectiveCurveTo(23.0f, 4.67f, 23.0f, 5.5f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _panTool = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
