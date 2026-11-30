package androidx.compose.material.icons.automirrored.filled;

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

/* JADX INFO: compiled from: FactCheck.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_factCheck", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FactCheck", "Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;", "getFactCheck", "(Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FactCheckKt {
    private static ImageVector _factCheck;

    static {
    }

    public static final ImageVector getFactCheck(Icons.AutoMirrored.Filled r19) {
        ImageVector r0 = _factCheck;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("AutoMirrored.Filled.FactCheck", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, true, 96, null);
        int r3 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 3.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 3.0f, 2.0f, 3.9f, 2.0f, 5.0f);
        r12.verticalLineToRelative(14.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(5.0f);
        r12.curveTo(22.0f, 3.9f, 21.1f, 3.0f, 20.0f, 3.0f);
        r12.close();
        r12.moveTo(10.0f, 17.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        r12.moveTo(10.0f, 13.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        r12.moveTo(10.0f, 9.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(14.82f, 15.0f);
        r12.lineTo(12.0f, 12.16f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(1.41f, 1.42f);
        r12.lineTo(17.99f, 9.0f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.lineTo(14.82f, 15.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _factCheck = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
