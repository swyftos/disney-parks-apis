package androidx.compose.material.icons.outlined;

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

/* JADX INFO: compiled from: QueryStats.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_queryStats", "Landroidx/compose/ui/graphics/vector/ImageVector;", "QueryStats", "Landroidx/compose/material/icons/Icons$Outlined;", "getQueryStats", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class QueryStatsKt {
    private static ImageVector _queryStats;

    static {
    }

    public static final ImageVector getQueryStats(Icons.Outlined r19) {
        ImageVector r0 = _queryStats;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.QueryStats", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.88f, 18.47f);
        r12.curveToRelative(0.44f, -0.7f, 0.7f, -1.51f, 0.7f, -2.39f);
        r12.curveToRelative(0.0f, -2.49f, -2.01f, -4.5f, -4.5f, -4.5f);
        r12.reflectiveCurveToRelative(-4.5f, 2.01f, -4.5f, 4.5f);
        r12.reflectiveCurveToRelative(2.01f, 4.5f, 4.49f, 4.5f);
        r12.curveToRelative(0.88f, 0.0f, 1.7f, -0.26f, 2.39f, -0.7f);
        r12.lineTo(21.58f, 23.0f);
        r12.lineTo(23.0f, 21.58f);
        r12.lineTo(19.88f, 18.47f);
        r12.close();
        r12.moveTo(16.08f, 18.58f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        r12.curveToRelative(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        r12.reflectiveCurveToRelative(2.5f, 1.12f, 2.5f, 2.5f);
        r12.curveTo(18.58f, 17.46f, 17.46f, 18.58f, 16.08f, 18.58f);
        r12.close();
        r12.moveTo(15.72f, 10.08f);
        r12.curveToRelative(-0.74f, 0.02f, -1.45f, 0.18f, -2.1f, 0.45f);
        r12.lineToRelative(-0.55f, -0.83f);
        r12.lineToRelative(-3.8f, 6.18f);
        r12.lineToRelative(-3.01f, -3.52f);
        r12.lineToRelative(-3.63f, 5.81f);
        r12.lineTo(1.0f, 17.0f);
        r12.lineToRelative(5.0f, -8.0f);
        r12.lineToRelative(3.0f, 3.5f);
        r12.lineTo(13.0f, 6.0f);
        r12.curveTo(13.0f, 6.0f, 15.72f, 10.08f, 15.72f, 10.08f);
        r12.close();
        r12.moveTo(18.31f, 10.58f);
        r12.curveToRelative(-0.64f, -0.28f, -1.33f, -0.45f, -2.05f, -0.49f);
        r12.curveToRelative(0.0f, 0.0f, 5.12f, -8.09f, 5.12f, -8.09f);
        r12.lineTo(23.0f, 3.18f);
        r12.lineTo(18.31f, 10.58f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _queryStats = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
