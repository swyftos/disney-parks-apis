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

/* JADX INFO: compiled from: Swipe.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_swipe", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Swipe", "Landroidx/compose/material/icons/Icons$Sharp;", "getSwipe", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwipeKt {
    private static ImageVector _swipe;

    static {
    }

    public static final ImageVector getSwipe(Icons.Sharp r20) {
        ImageVector r0 = _swipe;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.Swipe", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.13f, 3.87f);
        r12.curveTo(18.69f, 2.17f, 15.6f, 1.0f, 12.0f, 1.0f);
        r12.reflectiveCurveTo(5.31f, 2.17f, 3.87f, 3.87f);
        r12.lineTo(2.0f, 2.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.lineTo(4.93f, 4.93f);
        r12.curveToRelative(1.0f, -1.29f, 3.7f, -2.43f, 7.07f, -2.43f);
        r12.reflectiveCurveToRelative(6.07f, 1.14f, 7.07f, 2.43f);
        r12.lineTo(17.0f, 7.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.verticalLineTo(2.0f);
        r12.lineTo(20.13f, 3.87f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(13.0f, 12.5f);
        r15.verticalLineToRelative(-6.0f);
        r15.curveTo(13.0f, 5.67f, 12.33f, 5.0f, 11.5f, 5.0f);
        r15.reflectiveCurveTo(10.0f, 5.67f, 10.0f, 6.5f);
        r15.verticalLineToRelative(10.74f);
        r15.lineToRelative(-4.04f, -0.85f);
        r15.lineToRelative(-1.21f, 1.23f);
        r15.lineTo(10.13f, 23.0f);
        r15.horizontalLineToRelative(8.97f);
        r15.lineToRelative(1.09f, -7.64f);
        r15.lineToRelative(-6.11f, -2.86f);
        r15.horizontalLineTo(13.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _swipe = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
