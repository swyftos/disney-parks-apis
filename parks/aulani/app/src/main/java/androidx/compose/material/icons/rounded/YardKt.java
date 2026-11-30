package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: Yard.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_yard", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Yard", "Landroidx/compose/material/icons/Icons$Rounded;", "getYard", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class YardKt {
    private static ImageVector _yard;

    static {
    }

    public static final ImageVector getYard(Icons.Rounded r20) {
        ImageVector r0 = _yard;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Yard", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveTo(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        r12.close();
        r12.moveTo(8.0f, 8.22f);
        r12.curveToRelative(0.0f, -0.86f, 0.7f, -1.56f, 1.56f, -1.56f);
        r12.curveToRelative(0.33f, 0.0f, 0.64f, 0.1f, 0.89f, 0.28f);
        r12.lineToRelative(-0.01f, -0.12f);
        r12.curveToRelative(0.0f, -0.86f, 0.7f, -1.56f, 1.56f, -1.56f);
        r12.reflectiveCurveToRelative(1.56f, 0.7f, 1.56f, 1.56f);
        r12.lineToRelative(-0.01f, 0.12f);
        r12.curveToRelative(0.26f, -0.18f, 0.56f, -0.28f, 0.89f, -0.28f);
        r12.curveToRelative(0.86f, 0.0f, 1.56f, 0.7f, 1.56f, 1.56f);
        r12.curveToRelative(0.0f, 0.62f, -0.37f, 1.16f, -0.89f, 1.4f);
        r12.curveTo(15.63f, 9.87f, 16.0f, 10.41f, 16.0f, 11.03f);
        r12.curveToRelative(0.0f, 0.86f, -0.7f, 1.56f, -1.56f, 1.56f);
        r12.curveToRelative(-0.33f, 0.0f, -0.64f, -0.11f, -0.89f, -0.28f);
        r12.lineToRelative(0.01f, 0.12f);
        r12.curveToRelative(0.0f, 0.86f, -0.7f, 1.56f, -1.56f, 1.56f);
        r12.reflectiveCurveToRelative(-1.56f, -0.7f, -1.56f, -1.56f);
        r12.lineToRelative(0.01f, -0.12f);
        r12.curveToRelative(-0.26f, 0.18f, -0.56f, 0.28f, -0.89f, 0.28f);
        r12.curveTo(8.7f, 12.59f, 8.0f, 11.89f, 8.0f, 11.03f);
        r12.curveToRelative(0.0f, -0.62f, 0.37f, -1.16f, 0.89f, -1.4f);
        r12.curveTo(8.37f, 9.38f, 8.0f, 8.84f, 8.0f, 8.22f);
        r12.close();
        r12.moveTo(12.0f, 19.0f);
        r12.curveToRelative(-2.83f, 0.0f, -5.21f, -1.97f, -5.84f, -4.61f);
        r12.curveToRelative(-0.18f, -0.74f, 0.49f, -1.4f, 1.23f, -1.23f);
        r12.curveTo(10.03f, 13.79f, 12.0f, 16.17f, 12.0f, 19.0f);
        r12.curveToRelative(0.0f, -2.83f, 1.97f, -5.21f, 4.61f, -5.84f);
        r12.curveToRelative(0.74f, -0.18f, 1.4f, 0.49f, 1.23f, 1.23f);
        r12.curveTo(17.21f, 17.03f, 14.83f, 19.0f, 12.0f, 19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 9.62f);
        r15.moveToRelative(-1.56f, 0.0f);
        r15.arcToRelative(1.56f, 1.56f, 0.0f, true, true, 3.12f, 0.0f);
        r15.arcToRelative(1.56f, 1.56f, 0.0f, true, true, -3.12f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _yard = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
