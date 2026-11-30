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

/* JADX INFO: compiled from: FitnessCenter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fitnessCenter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FitnessCenter", "Landroidx/compose/material/icons/Icons$Outlined;", "getFitnessCenter", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FitnessCenterKt {
    private static ImageVector _fitnessCenter;

    static {
    }

    public static final ImageVector getFitnessCenter(Icons.Outlined r18) {
        ImageVector r0 = _fitnessCenter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FitnessCenter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(20.57f, 14.86f);
        r2.lineTo(22.0f, 13.43f);
        r2.lineTo(20.57f, 12.0f);
        r2.lineTo(17.0f, 15.57f);
        r2.lineTo(8.43f, 7.0f);
        r2.lineTo(12.0f, 3.43f);
        r2.lineTo(10.57f, 2.0f);
        r2.lineTo(9.14f, 3.43f);
        r2.lineTo(7.71f, 2.0f);
        r2.lineTo(5.57f, 4.14f);
        r2.lineTo(4.14f, 2.71f);
        r2.lineTo(2.71f, 4.14f);
        r2.lineToRelative(1.43f, 1.43f);
        r2.lineTo(2.0f, 7.71f);
        r2.lineToRelative(1.43f, 1.43f);
        r2.lineTo(2.0f, 10.57f);
        r2.lineTo(3.43f, 12.0f);
        r2.lineTo(7.0f, 8.43f);
        r2.lineTo(15.57f, 17.0f);
        r2.lineTo(12.0f, 20.57f);
        r2.lineTo(13.43f, 22.0f);
        r2.lineToRelative(1.43f, -1.43f);
        r2.lineTo(16.29f, 22.0f);
        r2.lineToRelative(2.14f, -2.14f);
        r2.lineToRelative(1.43f, 1.43f);
        r2.lineToRelative(1.43f, -1.43f);
        r2.lineToRelative(-1.43f, -1.43f);
        r2.lineTo(22.0f, 16.29f);
        r2.lineToRelative(-1.43f, -1.43f);
        r2.close();
        ImageVector r4 = ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fitnessCenter = r4;
        Intrinsics.checkNotNull(r4);
        return r4;
    }
}
