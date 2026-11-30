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

/* JADX INFO: compiled from: ScubaDiving.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_scubaDiving", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ScubaDiving", "Landroidx/compose/material/icons/Icons$Outlined;", "getScubaDiving", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScubaDivingKt {
    private static ImageVector _scubaDiving;

    static {
    }

    public static final ImageVector getScubaDiving(Icons.Outlined r19) {
        ImageVector r0 = _scubaDiving;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ScubaDiving", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.0f, 13.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveTo(1.0f, 14.1f, 1.0f, 13.0f);
        r12.close();
        r12.moveTo(8.89f, 10.11f);
        r12.lineToRelative(4.53f, -1.21f);
        r12.lineTo(12.64f, 6.0f);
        r12.lineTo(8.11f, 7.21f);
        r12.curveToRelative(-0.8f, 0.21f, -1.28f, 1.04f, -1.06f, 1.84f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(7.27f, 9.85f, 8.09f, 10.33f, 8.89f, 10.11f);
        r12.close();
        r12.moveTo(20.5f, 5.9f);
        r12.lineTo(23.0f, 3.0f);
        r12.lineToRelative(-1.0f, -1.0f);
        r12.lineToRelative(-3.0f, 3.0f);
        r12.lineToRelative(-2.0f, 4.0f);
        r12.lineToRelative(-9.48f, 2.87f);
        r12.curveToRelative(-0.82f, 0.2f, -1.39f, 0.89f, -1.5f, 1.68f);
        r12.lineTo(5.24f, 18.0f);
        r12.lineTo(2.4f, 21.8f);
        r12.lineTo(4.0f, 23.0f);
        r12.lineToRelative(3.0f, -4.0f);
        r12.lineToRelative(1.14f, -3.14f);
        r12.lineTo(14.0f, 14.0f);
        r12.lineToRelative(5.0f, -3.5f);
        r12.lineTo(20.5f, 5.9f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _scubaDiving = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
