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

/* JADX INFO: compiled from: FitnessCenter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fitnessCenter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FitnessCenter", "Landroidx/compose/material/icons/Icons$Rounded;", "getFitnessCenter", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FitnessCenterKt {
    private static ImageVector _fitnessCenter;

    static {
    }

    public static final ImageVector getFitnessCenter(Icons.Rounded r19) {
        ImageVector r0 = _fitnessCenter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.FitnessCenter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.57f, 14.86f);
        r12.lineToRelative(0.72f, -0.72f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-0.02f, -0.02f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineTo(17.0f, 15.57f);
        r12.lineTo(8.43f, 7.0f);
        r12.lineToRelative(2.86f, -2.86f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-0.02f, -0.02f);
        r12.curveToRelative(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r12.lineToRelative(-0.72f, 0.72f);
        r12.lineToRelative(-0.72f, -0.72f);
        r12.curveToRelative(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        r12.lineTo(5.57f, 4.14f);
        r12.lineToRelative(-0.72f, -0.72f);
        r12.curveToRelative(-0.39f, -0.39f, -1.04f, -0.39f, -1.43f, 0.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.04f, 0.0f, 1.43f);
        r12.lineToRelative(0.72f, 0.72f);
        r12.lineTo(2.71f, 7.0f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.72f, 0.72f);
        r12.lineToRelative(-0.72f, 0.73f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.02f, 0.02f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineTo(7.0f, 8.43f);
        r12.lineTo(15.57f, 17.0f);
        r12.lineToRelative(-2.86f, 2.86f);
        r12.curveToRelative(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r12.lineToRelative(0.02f, 0.02f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(0.72f, -0.72f);
        r12.lineToRelative(0.72f, 0.72f);
        r12.curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r12.lineToRelative(1.43f, -1.43f);
        r12.lineToRelative(0.72f, 0.72f);
        r12.curveToRelative(0.39f, 0.39f, 1.04f, 0.39f, 1.43f, 0.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.04f, 0.0f, -1.43f);
        r12.lineToRelative(-0.72f, -0.72f);
        r12.lineTo(21.29f, 17.0f);
        r12.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r12.lineToRelative(-0.72f, -0.73f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fitnessCenter = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
