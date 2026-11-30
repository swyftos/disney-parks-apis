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

/* JADX INFO: compiled from: Recycling.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_recycling", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Recycling", "Landroidx/compose/material/icons/Icons$Rounded;", "getRecycling", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RecyclingKt {
    private static ImageVector _recycling;

    static {
    }

    public static final ImageVector getRecycling(Icons.Rounded r19) {
        ImageVector r0 = _recycling;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Recycling", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.2f, 7.41f);
        r12.curveTo(5.97f, 7.27f, 5.89f, 6.96f, 6.03f, 6.73f);
        r12.lineTo(7.2f, 4.78f);
        r12.lineToRelative(1.03f, -1.71f);
        r12.curveToRelative(0.39f, -0.65f, 1.33f, -0.65f, 1.72f, 0.0f);
        r12.lineToRelative(1.48f, 2.46f);
        r12.lineToRelative(-1.23f, 2.06f);
        r12.lineToRelative(-0.72f, 1.2f);
        r12.curveTo(9.32f, 9.02f, 9.01f, 9.1f, 8.77f, 8.96f);
        r12.lineTo(6.2f, 7.41f);
        r12.close();
        r12.moveTo(21.72f, 12.97f);
        r12.lineToRelative(-1.34f, -2.24f);
        r12.curveToRelative(-0.14f, -0.23f, -0.44f, -0.31f, -0.68f, -0.18f);
        r12.lineToRelative(-2.6f, 1.5f);
        r12.curveToRelative(-0.24f, 0.14f, -0.32f, 0.45f, -0.18f, 0.69f);
        r12.lineTo(18.87f, 16.0f);
        r12.lineToRelative(1.09f, 0.0f);
        r12.curveToRelative(0.61f, 0.0f, 1.2f, -0.26f, 1.59f, -0.73f);
        r12.curveTo(21.85f, 14.9f, 22.0f, 14.45f, 22.0f, 14.0f);
        r12.curveTo(22.0f, 13.64f, 21.9f, 13.29f, 21.72f, 12.97f);
        r12.close();
        r12.moveTo(16.0f, 21.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveToRelative(0.76f, 0.0f, 1.45f, -0.43f, 1.79f, -1.11f);
        r12.lineTo(20.74f, 17.0f);
        r12.horizontalLineTo(16.0f);
        r12.verticalLineToRelative(-0.79f);
        r12.curveToRelative(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        r12.lineToRelative(-2.79f, 2.79f);
        r12.curveToRelative(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        r12.lineToRelative(2.79f, 2.79f);
        r12.curveToRelative(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(9.5f, 17.0f);
        r12.horizontalLineTo(5.7f);
        r12.lineToRelative(-0.84f, 1.41f);
        r12.curveToRelative(-0.3f, 0.5f, -0.32f, 1.12f, -0.06f, 1.65f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveTo(5.08f, 20.63f, 5.67f, 21.0f, 6.32f, 21.0f);
        r12.horizontalLineTo(9.5f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(10.0f, 17.22f, 9.78f, 17.0f, 9.5f, 17.0f);
        r12.close();
        r12.moveTo(6.12f, 14.35f);
        r12.lineToRelative(0.7f, 0.42f);
        r12.curveToRelative(0.38f, 0.23f, 0.85f, -0.12f, 0.74f, -0.55f);
        r12.lineTo(6.6f, 10.38f);
        r12.curveTo(6.54f, 10.12f, 6.27f, 9.95f, 6.0f, 10.02f);
        r12.lineToRelative(-3.83f, 0.96f);
        r12.curveToRelative(-0.43f, 0.11f, -0.52f, 0.68f, -0.14f, 0.91f);
        r12.lineToRelative(0.66f, 0.4f);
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
        r12.lineTo(12.9f, 7.61f);
        r12.curveToRelative(-0.38f, 0.23f, -0.3f, 0.81f, 0.14f, 0.91f);
        r12.lineToRelative(3.83f, 0.96f);
        r12.curveToRelative(0.27f, 0.07f, 0.54f, -0.1f, 0.61f, -0.36f);
        r12.lineToRelative(0.96f, -3.83f);
        r12.curveToRelative(0.11f, -0.43f, -0.36f, -0.78f, -0.74f, -0.55f);
        r12.lineTo(17.02f, 5.14f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _recycling = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
