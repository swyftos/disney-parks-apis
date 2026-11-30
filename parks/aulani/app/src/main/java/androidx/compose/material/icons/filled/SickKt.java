package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: Sick.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_sick", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Sick", "Landroidx/compose/material/icons/Icons$Filled;", "getSick", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SickKt {
    private static ImageVector _sick;

    static {
    }

    public static final ImageVector getSick(Icons.Filled r19) {
        ImageVector r0 = _sick;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.Sick", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 9.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, 2.0f, -4.0f, 2.0f, -4.0f);
        r12.reflectiveCurveToRelative(2.0f, 2.9f, 2.0f, 4.0f);
        r12.curveTo(23.0f, 8.1f, 22.1f, 9.0f, 21.0f, 9.0f);
        r12.close();
        r12.moveTo(17.5f, 7.0f);
        r12.curveToRelative(0.0f, -0.73f, 0.41f, -1.71f, 0.92f, -2.66f);
        r12.curveTo(16.68f, 2.88f, 14.44f, 2.0f, 11.99f, 2.0f);
        r12.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.47f, 10.0f, 9.99f, 10.0f);
        r12.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.06f, -1.09f, -0.14f, -1.62f);
        r12.curveTo(21.58f, 10.45f, 21.3f, 10.5f, 21.0f, 10.5f);
        r12.curveTo(19.07f, 10.5f, 17.5f, 8.93f, 17.5f, 7.0f);
        r12.close();
        r12.moveTo(15.62f, 7.38f);
        r12.lineToRelative(1.06f, 1.06f);
        r12.lineTo(15.62f, 9.5f);
        r12.lineToRelative(1.06f, 1.06f);
        r12.lineToRelative(-1.06f, 1.06f);
        r12.lineTo(13.5f, 9.5f);
        r12.lineTo(15.62f, 7.38f);
        r12.close();
        r12.moveTo(7.32f, 8.44f);
        r12.lineToRelative(1.06f, -1.06f);
        r12.lineTo(10.5f, 9.5f);
        r12.lineToRelative(-2.12f, 2.12f);
        r12.lineToRelative(-1.06f, -1.06f);
        r12.lineTo(8.38f, 9.5f);
        r12.lineTo(7.32f, 8.44f);
        r12.close();
        r12.moveTo(15.44f, 17.0f);
        r12.curveToRelative(-0.69f, -1.19f, -1.97f, -2.0f, -3.44f, -2.0f);
        r12.reflectiveCurveToRelative(-2.75f, 0.81f, -3.44f, 2.0f);
        r12.horizontalLineTo(6.88f);
        r12.curveToRelative(0.3f, -0.76f, 0.76f, -1.43f, 1.34f, -1.99f);
        r12.lineTo(5.24f, 13.3f);
        r12.curveToRelative(-0.45f, 0.26f, -1.01f, 0.28f, -1.49f, 0.0f);
        r12.curveToRelative(-0.72f, -0.41f, -0.96f, -1.33f, -0.55f, -2.05f);
        r12.curveToRelative(0.41f, -0.72f, 1.33f, -0.96f, 2.05f, -0.55f);
        r12.curveToRelative(0.48f, 0.28f, 0.74f, 0.78f, 0.74f, 1.29f);
        r12.lineToRelative(3.58f, 2.07f);
        r12.curveToRelative(0.73f, -0.36f, 1.55f, -0.56f, 2.43f, -0.56f);
        r12.curveToRelative(2.33f, 0.0f, 4.32f, 1.45f, 5.12f, 3.5f);
        r12.horizontalLineTo(15.44f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _sick = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
