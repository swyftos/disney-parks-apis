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

/* JADX INFO: compiled from: TheaterComedy.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_theaterComedy", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TheaterComedy", "Landroidx/compose/material/icons/Icons$Sharp;", "getTheaterComedy", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TheaterComedyKt {
    private static ImageVector _theaterComedy;

    static {
    }

    public static final ImageVector getTheaterComedy(Icons.Sharp r19) {
        ImageVector r0 = _theaterComedy;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.TheaterComedy", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 2.0f);
        r12.verticalLineToRelative(5.5f);
        r12.horizontalLineToRelative(3.5f);
        r12.verticalLineToRelative(3.31f);
        r12.curveTo(14.55f, 9.8f, 15.64f, 9.0f, 16.99f, 9.0f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, 0.84f, 2.5f, 1.88f);
        r12.horizontalLineTo(14.5f);
        r12.verticalLineToRelative(3.56f);
        r12.curveTo(15.26f, 14.8f, 16.11f, 15.0f, 17.0f, 15.0f);
        r12.curveToRelative(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(11.0f);
        r12.close();
        r12.moveTo(15.0f, 7.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(15.55f, 7.5f, 15.0f, 7.5f);
        r12.close();
        r12.moveTo(19.0f, 7.5f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveTo(19.55f, 7.5f, 19.0f, 7.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(1.0f, 16.0f);
        r15.curveToRelative(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        r15.reflectiveCurveToRelative(6.0f, -2.69f, 6.0f, -6.0f);
        r15.verticalLineTo(9.0f);
        r15.horizontalLineTo(1.0f);
        r15.verticalLineTo(16.0f);
        r15.close();
        r15.moveTo(7.0f, 17.88f);
        r15.curveToRelative(-1.38f, 0.0f, -2.5f, -0.84f, -2.5f, -1.88f);
        r15.horizontalLineToRelative(5.0f);
        r15.curveTo(9.5f, 17.04f, 8.38f, 17.88f, 7.0f, 17.88f);
        r15.close();
        r15.moveTo(9.0f, 12.5f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.reflectiveCurveTo(8.45f, 12.5f, 9.0f, 12.5f);
        r15.close();
        r15.moveTo(5.0f, 12.5f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r15.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r15.reflectiveCurveTo(4.45f, 12.5f, 5.0f, 12.5f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _theaterComedy = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
