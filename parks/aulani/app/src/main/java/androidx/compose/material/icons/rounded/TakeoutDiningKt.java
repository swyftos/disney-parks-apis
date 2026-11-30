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

/* JADX INFO: compiled from: TakeoutDining.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_takeoutDining", "Landroidx/compose/ui/graphics/vector/ImageVector;", "TakeoutDining", "Landroidx/compose/material/icons/Icons$Rounded;", "getTakeoutDining", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TakeoutDiningKt {
    private static ImageVector _takeoutDining;

    static {
    }

    public static final ImageVector getTakeoutDining(Icons.Rounded r19) {
        ImageVector r0 = _takeoutDining;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.TakeoutDining", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.29f, 6.75f);
        r12.curveToRelative(-0.39f, -0.39f, -1.01f, -0.39f, -1.4f, 0.0f);
        r12.lineTo(19.0f, 7.63f);
        r12.lineToRelative(0.03f, -0.56f);
        r12.lineToRelative(-3.46f, -3.48f);
        r12.curveTo(15.19f, 3.21f, 14.68f, 3.0f, 14.15f, 3.0f);
        r12.horizontalLineToRelative(-4.3f);
        r12.curveTo(9.32f, 3.0f, 8.81f, 3.21f, 8.43f, 3.59f);
        r12.lineTo(4.97f, 7.07f);
        r12.lineTo(5.0f, 7.57f);
        r12.lineTo(4.11f, 6.7f);
        r12.curveTo(3.72f, 6.32f, 3.1f, 6.32f, 2.72f, 6.71f);
        r12.lineTo(2.7f, 6.73f);
        r12.curveTo(2.32f, 7.12f, 2.32f, 7.75f, 2.72f, 8.13f);
        r12.lineTo(4.66f, 10.0f);
        r12.horizontalLineToRelative(14.69f);
        r12.lineToRelative(1.92f, -1.84f);
        r12.curveTo(21.67f, 7.78f, 21.68f, 7.14f, 21.29f, 6.75f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(5.79f, 18.15f);
        r15.curveTo(5.87f, 19.19f, 6.74f, 20.0f, 7.79f, 20.0f);
        r15.horizontalLineToRelative(8.43f);
        r15.curveToRelative(1.05f, 0.0f, 1.92f, -0.81f, 1.99f, -1.85f);
        r15.lineToRelative(0.49f, -6.6f);
        r15.horizontalLineTo(5.3f);
        r15.lineTo(5.79f, 18.15f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _takeoutDining = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
