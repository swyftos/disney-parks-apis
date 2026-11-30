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

/* JADX INFO: compiled from: AllOut.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_allOut", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AllOut", "Landroidx/compose/material/icons/Icons$Filled;", "getAllOut", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AllOutKt {
    private static ImageVector _allOut;

    static {
    }

    public static final ImageVector getAllOut(Icons.Filled r19) {
        ImageVector r0 = _allOut;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.AllOut", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.21f, 4.16f);
        r12.lineToRelative(4.0f, 4.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.close();
        r12.moveTo(20.21f, 16.16f);
        r12.lineToRelative(-4.0f, 4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.close();
        r12.moveTo(8.21f, 20.16f);
        r12.lineToRelative(-4.0f, -4.0f);
        r12.verticalLineToRelative(4.0f);
        r12.close();
        r12.moveTo(4.21f, 8.16f);
        r12.lineToRelative(4.0f, -4.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.close();
        r12.moveTo(17.16f, 7.21f);
        r12.curveToRelative(-2.73f, -2.73f, -7.17f, -2.73f, -9.9f, 0.0f);
        r12.reflectiveCurveToRelative(-2.73f, 7.17f, 0.0f, 9.9f);
        r12.reflectiveCurveToRelative(7.17f, 2.73f, 9.9f, 0.0f);
        r12.reflectiveCurveToRelative(2.73f, -7.16f, 0.0f, -9.9f);
        r12.close();
        r12.moveTo(16.06f, 16.01f);
        r12.curveToRelative(-2.13f, 2.13f, -5.57f, 2.13f, -7.7f, 0.0f);
        r12.reflectiveCurveToRelative(-2.13f, -5.57f, 0.0f, -7.7f);
        r12.reflectiveCurveToRelative(5.57f, -2.13f, 7.7f, 0.0f);
        r12.reflectiveCurveToRelative(2.13f, 5.57f, 0.0f, 7.7f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _allOut = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
