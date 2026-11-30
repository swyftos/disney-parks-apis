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

/* JADX INFO: compiled from: DownhillSkiing.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_downhillSkiing", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DownhillSkiing", "Landroidx/compose/material/icons/Icons$Outlined;", "getDownhillSkiing", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DownhillSkiingKt {
    private static ImageVector _downhillSkiing;

    static {
    }

    public static final ImageVector getDownhillSkiing(Icons.Outlined r19) {
        ImageVector r0 = _downhillSkiing;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DownhillSkiing", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.5f, 4.5f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(-2.0f, -0.9f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(18.5f, 3.4f, 18.5f, 4.5f);
        r12.close();
        r12.moveTo(15.78f, 20.9f);
        r12.lineToRelative(0.76f, 0.27f);
        r12.curveToRelative(0.62f, 0.21f, 1.27f, 0.33f, 1.96f, 0.33f);
        r12.curveToRelative(0.84f, 0.0f, 1.65f, -0.18f, 2.38f, -0.5f);
        r12.lineTo(22.0f, 22.13f);
        r12.curveTo(20.95f, 22.68f, 19.76f, 23.0f, 18.5f, 23.0f);
        r12.curveToRelative(-0.86f, 0.0f, -1.68f, -0.14f, -2.45f, -0.41f);
        r12.lineTo(2.0f, 17.47f);
        r12.lineToRelative(0.5f, -1.41f);
        r12.lineToRelative(6.9f, 2.51f);
        r12.lineToRelative(1.72f, -4.44f);
        r12.lineTo(7.55f, 10.4f);
        r12.curveTo(6.66f, 9.46f, 6.88f, 7.93f, 8.0f, 7.28f);
        r12.lineToRelative(3.48f, -2.01f);
        r12.curveToRelative(1.1f, -0.64f, 2.52f, -0.1f, 2.91f, 1.11f);
        r12.lineToRelative(0.33f, 1.08f);
        r12.curveToRelative(0.44f, 1.42f, 1.48f, 2.57f, 2.83f, 3.14f);
        r12.lineTo(18.07f, 9.0f);
        r12.lineToRelative(1.43f, 0.46f);
        r12.lineToRelative(-1.12f, 3.45f);
        r12.curveToRelative(-2.45f, -0.4f, -4.48f, -2.07f, -5.38f, -4.32f);
        r12.lineToRelative(-2.53f, 1.45f);
        r12.lineToRelative(3.03f, 3.46f);
        r12.lineToRelative(-2.22f, 5.76f);
        r12.lineToRelative(3.09f, 1.12f);
        r12.lineToRelative(2.1f, -6.44f);
        r12.horizontalLineToRelative(0.0f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.46f, 0.18f, 0.94f, 0.31f, 1.44f, 0.41f);
        r12.lineTo(15.78f, 20.9f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _downhillSkiing = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
