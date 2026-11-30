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

/* JADX INFO: compiled from: Stadium.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_stadium", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Stadium", "Landroidx/compose/material/icons/Icons$Outlined;", "getStadium", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class StadiumKt {
    private static ImageVector _stadium;

    static {
    }

    public static final ImageVector getStadium(Icons.Outlined r19) {
        ImageVector r0 = _stadium;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Stadium", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.0f, 5.0f);
        r12.lineTo(3.0f, 7.0f);
        r12.verticalLineTo(3.0f);
        r12.lineTo(7.0f, 5.0f);
        r12.close();
        r12.moveTo(18.0f, 3.0f);
        r12.verticalLineToRelative(4.0f);
        r12.lineToRelative(4.0f, -2.0f);
        r12.lineTo(18.0f, 3.0f);
        r12.close();
        r12.moveTo(11.0f, 2.0f);
        r12.verticalLineToRelative(4.0f);
        r12.lineToRelative(4.0f, -2.0f);
        r12.lineTo(11.0f, 2.0f);
        r12.close();
        r12.moveTo(13.0f, 18.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.lineToRelative(0.0f, 4.0f);
        r12.curveToRelative(-5.05f, -0.15f, -9.0f, -1.44f, -9.0f, -3.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.curveToRelative(0.0f, -1.66f, 4.48f, -3.0f, 10.0f, -3.0f);
        r12.reflectiveCurveToRelative(10.0f, 1.34f, 10.0f, 3.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 1.56f, -3.95f, 2.85f, -9.0f, 3.0f);
        r12.lineTo(13.0f, 18.0f);
        r12.close();
        r12.moveTo(5.0f, 10.04f);
        r12.curveTo(6.38f, 10.53f, 8.77f, 11.0f, 12.0f, 11.0f);
        r12.reflectiveCurveToRelative(5.62f, -0.47f, 7.0f, -0.96f);
        r12.curveTo(19.0f, 9.86f, 16.22f, 9.0f, 12.0f, 9.0f);
        r12.reflectiveCurveTo(5.0f, 9.86f, 5.0f, 10.04f);
        r12.close();
        r12.moveTo(20.0f, 11.8f);
        r12.curveToRelative(-1.82f, 0.73f, -4.73f, 1.2f, -8.0f, 1.2f);
        r12.reflectiveCurveToRelative(-6.18f, -0.47f, -8.0f, -1.2f);
        r12.verticalLineToRelative(6.78f);
        r12.curveToRelative(0.61f, 0.41f, 2.36f, 1.01f, 5.0f, 1.28f);
        r12.verticalLineTo(16.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(3.86f);
        r12.curveToRelative(2.64f, -0.27f, 4.39f, -0.87f, 5.0f, -1.28f);
        r12.verticalLineTo(11.8f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _stadium = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
