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

/* JADX INFO: compiled from: LeakRemove.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_leakRemove", "Landroidx/compose/ui/graphics/vector/ImageVector;", "LeakRemove", "Landroidx/compose/material/icons/Icons$Outlined;", "getLeakRemove", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LeakRemoveKt {
    private static ImageVector _leakRemove;

    static {
    }

    public static final ImageVector getLeakRemove(Icons.Outlined r19) {
        ImageVector r0 = _leakRemove;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.LeakRemove", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.0f, 3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, 1.35f, -0.31f, 2.63f, -0.84f, 3.77f);
        r12.lineToRelative(1.49f, 1.49f);
        r12.curveTo(13.51f, 6.7f, 14.0f, 4.91f, 14.0f, 3.0f);
        r12.close();
        r12.moveTo(21.0f, 12.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-1.91f, 0.0f, -3.7f, 0.49f, -5.27f, 1.35f);
        r12.lineToRelative(1.49f, 1.49f);
        r12.curveToRelative(1.15f, -0.53f, 2.43f, -0.84f, 3.78f, -0.84f);
        r12.close();
        r12.moveTo(21.0f, 16.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(-0.79f, 0.0f, -1.54f, 0.13f, -2.24f, 0.37f);
        r12.lineToRelative(1.68f, 1.68f);
        r12.curveToRelative(0.19f, -0.01f, 0.37f, -0.05f, 0.56f, -0.05f);
        r12.close();
        r12.moveTo(10.0f, 3.0f);
        r12.lineTo(8.0f, 3.0f);
        r12.curveToRelative(0.0f, 0.19f, -0.04f, 0.37f, -0.06f, 0.56f);
        r12.lineToRelative(1.68f, 1.68f);
        r12.curveToRelative(0.25f, -0.7f, 0.38f, -1.46f, 0.38f, -2.24f);
        r12.close();
        r12.moveTo(4.41f, 2.86f);
        r12.lineTo(3.0f, 4.27f);
        r12.lineToRelative(2.84f, 2.84f);
        r12.curveTo(5.03f, 7.67f, 4.06f, 8.0f, 3.0f, 8.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(1.61f, 0.0f, 3.09f, -0.55f, 4.27f, -1.46f);
        r12.lineTo(8.7f, 9.97f);
        r12.curveTo(7.14f, 11.24f, 5.16f, 12.0f, 3.0f, 12.0f);
        r12.verticalLineToRelative(2.0f);
        r12.curveToRelative(2.72f, 0.0f, 5.2f, -0.99f, 7.11f, -2.62f);
        r12.lineToRelative(2.51f, 2.51f);
        r12.curveTo(10.99f, 15.81f, 10.0f, 18.29f, 10.0f, 21.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -2.16f, 0.76f, -4.14f, 2.03f, -5.7f);
        r12.lineToRelative(1.43f, 1.43f);
        r12.curveTo(14.55f, 17.91f, 14.0f, 19.39f, 14.0f, 21.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveToRelative(0.0f, -1.06f, 0.33f, -2.03f, 0.89f, -2.84f);
        r12.lineTo(19.73f, 21.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(4.41f, 2.86f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _leakRemove = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
