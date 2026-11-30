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

/* JADX INFO: compiled from: HomeRepairService.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_homeRepairService", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HomeRepairService", "Landroidx/compose/material/icons/Icons$Filled;", "getHomeRepairService", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HomeRepairServiceKt {
    private static ImageVector _homeRepairService;

    static {
    }

    public static final ImageVector getHomeRepairService(Icons.Filled r19) {
        ImageVector r0 = _homeRepairService;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.HomeRepairService", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(18.0f, 16.0f);
        r2.lineToRelative(-2.0f, 0.0f);
        r2.lineToRelative(0.0f, -1.0f);
        r2.lineToRelative(-8.0f, 0.0f);
        r2.lineToRelative(0.0f, 1.0f);
        r2.lineToRelative(-2.0f, 0.0f);
        r2.lineToRelative(0.0f, -1.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.lineToRelative(0.0f, 5.0f);
        r2.lineToRelative(20.0f, 0.0f);
        r2.lineToRelative(0.0f, -5.0f);
        r2.lineToRelative(-4.0f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(20.0f, 8.0f);
        r14.horizontalLineToRelative(-3.0f);
        r14.verticalLineTo(6.0f);
        r14.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r14.horizontalLineTo(9.0f);
        r14.curveTo(7.9f, 4.0f, 7.0f, 4.9f, 7.0f, 6.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineTo(4.0f);
        r14.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r14.verticalLineToRelative(4.0f);
        r14.horizontalLineToRelative(4.0f);
        r14.verticalLineToRelative(-2.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(8.0f);
        r14.verticalLineToRelative(-2.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(4.0f);
        r14.verticalLineToRelative(-4.0f);
        r14.curveTo(22.0f, 8.9f, 21.1f, 8.0f, 20.0f, 8.0f);
        r14.close();
        r14.moveTo(15.0f, 8.0f);
        r14.horizontalLineTo(9.0f);
        r14.verticalLineTo(6.0f);
        r14.horizontalLineToRelative(6.0f);
        r14.verticalLineTo(8.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _homeRepairService = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
