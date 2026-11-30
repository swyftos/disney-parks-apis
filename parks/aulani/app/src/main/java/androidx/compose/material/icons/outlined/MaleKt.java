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

/* JADX INFO: compiled from: Male.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_male", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Male", "Landroidx/compose/material/icons/Icons$Outlined;", "getMale", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MaleKt {
    private static ImageVector _male;

    static {
    }

    public static final ImageVector getMale(Icons.Outlined r19) {
        ImageVector r0 = _male;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Male", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(9.5f, 11.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.5f, 1.57f, 3.5f, 3.5f);
        r12.reflectiveCurveTo(11.43f, 18.0f, 9.5f, 18.0f);
        r12.reflectiveCurveTo(6.0f, 16.43f, 6.0f, 14.5f);
        r12.reflectiveCurveTo(7.57f, 11.0f, 9.5f, 11.0f);
        r12.close();
        r12.moveTo(9.5f, 9.0f);
        r12.curveTo(6.46f, 9.0f, 4.0f, 11.46f, 4.0f, 14.5f);
        r12.reflectiveCurveTo(6.46f, 20.0f, 9.5f, 20.0f);
        r12.reflectiveCurveToRelative(5.5f, -2.46f, 5.5f, -5.5f);
        r12.curveToRelative(0.0f, -1.16f, -0.36f, -2.23f, -0.97f, -3.12f);
        r12.lineTo(18.0f, 7.42f);
        r12.verticalLineTo(10.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.58f);
        r12.lineToRelative(-3.97f, 3.97f);
        r12.curveTo(11.73f, 9.36f, 10.66f, 9.0f, 9.5f, 9.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _male = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
