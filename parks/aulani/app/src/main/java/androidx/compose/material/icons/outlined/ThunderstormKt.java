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

/* JADX INFO: compiled from: Thunderstorm.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_thunderstorm", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Thunderstorm", "Landroidx/compose/material/icons/Icons$Outlined;", "getThunderstorm", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThunderstormKt {
    private static ImageVector _thunderstorm;

    static {
    }

    public static final ImageVector getThunderstorm(Icons.Outlined r19) {
        ImageVector r0 = _thunderstorm;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Thunderstorm", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.92f, 7.02f);
        r12.curveTo(17.45f, 4.18f, 14.97f, 2.0f, 12.0f, 2.0f);
        r12.curveTo(9.82f, 2.0f, 7.83f, 3.18f, 6.78f, 5.06f);
        r12.curveTo(4.09f, 5.41f, 2.0f, 7.74f, 2.0f, 10.5f);
        r12.curveTo(2.0f, 13.53f, 4.47f, 16.0f, 7.5f, 16.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.curveToRelative(2.48f, 0.0f, 4.5f, -2.02f, 4.5f, -4.5f);
        r12.curveTo(22.0f, 9.16f, 20.21f, 7.23f, 17.92f, 7.02f);
        r12.close();
        r12.moveTo(17.5f, 14.0f);
        r12.horizontalLineToRelative(-10.0f);
        r12.curveTo(5.57f, 14.0f, 4.0f, 12.43f, 4.0f, 10.5f);
        r12.curveToRelative(0.0f, -1.74f, 1.31f, -3.23f, 3.04f, -3.46f);
        r12.lineToRelative(0.99f, -0.13f);
        r12.lineToRelative(0.49f, -0.87f);
        r12.curveTo(9.23f, 4.78f, 10.56f, 4.0f, 12.0f, 4.0f);
        r12.curveToRelative(1.94f, 0.0f, 3.63f, 1.44f, 3.95f, 3.35f);
        r12.lineToRelative(0.25f, 1.52f);
        r12.lineToRelative(1.54f, 0.14f);
        r12.curveTo(19.01f, 9.13f, 20.0f, 10.22f, 20.0f, 11.5f);
        r12.curveTo(20.0f, 12.88f, 18.88f, 14.0f, 17.5f, 14.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(14.8f, 17.0f);
        r2.lineToRelative(-2.9f, 3.32f);
        r2.lineToRelative(2.0f, 1.0f);
        r2.lineToRelative(-2.35f, 2.68f);
        r2.lineToRelative(2.65f, 0.0f);
        r2.lineToRelative(2.9f, -3.32f);
        r2.lineToRelative(-2.0f, -1.0f);
        r2.lineToRelative(2.35f, -2.68f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(8.8f, 17.0f);
        r9.lineToRelative(-2.9f, 3.32f);
        r9.lineToRelative(2.0f, 1.0f);
        r9.lineToRelative(-2.35f, 2.68f);
        r9.lineToRelative(2.65f, 0.0f);
        r9.lineToRelative(2.9f, -3.32f);
        r9.lineToRelative(-2.0f, -1.0f);
        r9.lineToRelative(2.35f, -2.68f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _thunderstorm = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
