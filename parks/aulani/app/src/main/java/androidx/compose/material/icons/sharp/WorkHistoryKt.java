package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: WorkHistory.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_workHistory", "Landroidx/compose/ui/graphics/vector/ImageVector;", "WorkHistory", "Landroidx/compose/material/icons/Icons$Sharp;", "getWorkHistory", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WorkHistoryKt {
    private static ImageVector _workHistory;

    static {
    }

    public static final ImageVector getWorkHistory(Icons.Sharp r19) {
        ImageVector r0 = _workHistory;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.WorkHistory", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(16.66f, 11.13f);
        r12.curveToRelative(2.0f, -0.37f, 3.88f, 0.11f, 5.34f, 1.13f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(15.0f);
        r12.horizontalLineToRelative(9.68f);
        r12.curveToRelative(-0.63f, -1.33f, -0.87f, -2.88f, -0.52f, -4.51f);
        r12.curveTo(11.75f, 13.79f, 13.94f, 11.63f, 16.66f, 11.13f);
        r12.close();
        r12.moveTo(10.0f, 4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(4.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(18.0f, 13.0f);
        r15.curveToRelative(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        r15.reflectiveCurveToRelative(2.24f, 5.0f, 5.0f, 5.0f);
        r15.reflectiveCurveToRelative(5.0f, -2.24f, 5.0f, -5.0f);
        r15.reflectiveCurveTo(20.76f, 13.0f, 18.0f, 13.0f);
        r15.close();
        r15.moveTo(19.65f, 20.35f);
        r15.lineToRelative(-2.15f, -2.15f);
        r15.verticalLineTo(15.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(2.79f);
        r15.lineToRelative(1.85f, 1.85f);
        r15.lineTo(19.65f, 20.35f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _workHistory = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
