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

/* JADX INFO: compiled from: Recycling.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_recycling", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Recycling", "Landroidx/compose/material/icons/Icons$Outlined;", "getRecycling", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RecyclingKt {
    private static ImageVector _recycling;

    static {
    }

    public static final ImageVector getRecycling(Icons.Outlined r19) {
        ImageVector r0 = _recycling;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Recycling", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(5.77f, 7.15f);
        r12.lineTo(7.2f, 4.78f);
        r12.lineToRelative(1.03f, -1.71f);
        r12.curveToRelative(0.39f, -0.65f, 1.33f, -0.65f, 1.72f, 0.0f);
        r12.lineToRelative(1.48f, 2.46f);
        r12.lineToRelative(-1.23f, 2.06f);
        r12.lineTo(9.2f, 9.21f);
        r12.lineTo(5.77f, 7.15f);
        r12.close();
        r12.moveTo(21.72f, 12.97f);
        r12.lineToRelative(-1.6f, -2.66f);
        r12.lineToRelative(-3.46f, 2.0f);
        r12.lineTo(18.87f, 16.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(0.76f, 0.0f, 1.45f, -0.43f, 1.79f, -1.11f);
        r12.curveTo(21.93f, 14.61f, 22.0f, 14.31f, 22.0f, 14.0f);
        r12.curveTo(22.0f, 13.64f, 21.9f, 13.29f, 21.72f, 12.97f);
        r12.close();
        r12.moveTo(16.0f, 21.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(0.76f, 0.0f, 1.45f, -0.43f, 1.79f, -1.11f);
        r12.lineTo(20.74f, 17.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.lineToRelative(-4.0f, 4.0f);
        r12.lineToRelative(4.0f, 4.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(10.0f, 17.0f);
        r12.horizontalLineTo(5.7f);
        r12.lineToRelative(-0.84f, 1.41f);
        r12.curveToRelative(-0.3f, 0.5f, -0.32f, 1.12f, -0.06f, 1.65f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(5.08f, 20.63f, 5.67f, 21.0f, 6.32f, 21.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        r12.moveTo(6.12f, 14.35f);
        r12.lineToRelative(1.73f, 1.04f);
        r12.lineTo(6.48f, 9.9f);
        r12.lineTo(1.0f, 11.27f);
        r12.lineToRelative(1.7f, 1.02f);
        r12.lineToRelative(-0.41f, 0.69f);
        r12.curveToRelative(-0.35f, 0.59f, -0.38f, 1.31f, -0.07f, 1.92f);
        r12.lineToRelative(1.63f, 3.26f);
        r12.lineTo(6.12f, 14.35f);
        r12.close();
        r12.moveTo(17.02f, 5.14f);
        r12.lineToRelative(-1.3f, -2.17f);
        r12.curveTo(15.35f, 2.37f, 14.7f, 2.0f, 14.0f, 2.0f);
        r12.horizontalLineToRelative(-3.53f);
        r12.lineToRelative(3.12f, 5.2f);
        r12.lineToRelative(-1.72f, 1.03f);
        r12.lineToRelative(5.49f, 1.37f);
        r12.lineToRelative(1.37f, -5.49f);
        r12.lineTo(17.02f, 5.14f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _recycling = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
