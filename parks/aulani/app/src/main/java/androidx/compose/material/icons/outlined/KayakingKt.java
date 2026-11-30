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

/* JADX INFO: compiled from: Kayaking.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_kayaking", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Kayaking", "Landroidx/compose/material/icons/Icons$Outlined;", "getKayaking", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KayakingKt {
    private static ImageVector _kayaking;

    static {
    }

    public static final ImageVector getKayaking(Icons.Outlined r19) {
        ImageVector r0 = _kayaking;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Kayaking", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 23.0f);
        r12.curveToRelative(-1.03f, 0.0f, -2.06f, -0.25f, -3.0f, -0.75f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(-1.89f, 1.0f, -4.11f, 1.0f, -6.0f, 0.0f);
        r12.curveToRelative(-1.89f, 1.0f, -4.11f, 1.0f, -6.0f, 0.0f);
        r12.curveTo(5.05f, 22.75f, 4.03f, 23.0f, 3.0f, 23.0f);
        r12.horizontalLineTo(2.0f);
        r12.lineToRelative(0.0f, -2.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(1.04f, 0.0f, 2.08f, -0.35f, 3.0f, -1.0f);
        r12.curveToRelative(1.83f, 1.3f, 4.17f, 1.3f, 6.0f, 0.0f);
        r12.curveToRelative(1.83f, 1.3f, 4.17f, 1.3f, 6.0f, 0.0f);
        r12.curveToRelative(0.91f, 0.65f, 1.96f, 1.0f, 3.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(12.0f, 5.5f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.reflectiveCurveToRelative(0.9f, 2.0f, 2.0f, 2.0f);
        r12.reflectiveCurveToRelative(2.0f, -0.9f, 2.0f, -2.0f);
        r12.reflectiveCurveTo(13.1f, 5.5f, 12.0f, 5.5f);
        r12.close();
        r12.moveTo(24.0f, 17.5f);
        r12.curveToRelative(0.0f, 0.0f, -1.52f, 0.71f, -3.93f, 1.37f);
        r12.curveToRelative(-0.82f, -0.23f, -1.53f, -0.75f, -2.07f, -1.37f);
        r12.curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3.0f, 1.5f);
        r12.reflectiveCurveToRelative(-2.27f, -0.66f, -3.0f, -1.5f);
        r12.curveToRelative(-0.73f, 0.84f, -1.8f, 1.5f, -3.0f, 1.5f);
        r12.reflectiveCurveToRelative(-2.27f, -0.66f, -3.0f, -1.5f);
        r12.curveToRelative(-0.54f, 0.61f, -1.25f, 1.13f, -2.07f, 1.37f);
        r12.curveTo(1.52f, 18.21f, 0.0f, 17.5f, 0.0f, 17.5f);
        r12.reflectiveCurveToRelative(2.93f, -1.36f, 7.13f, -2.08f);
        r12.lineToRelative(1.35f, -4.17f);
        r12.curveToRelative(0.31f, -0.95f, 1.32f, -1.47f, 2.27f, -1.16f);
        r12.curveToRelative(0.09f, 0.03f, 0.19f, 0.07f, 0.27f, 0.11f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.lineToRelative(2.47f, 1.3f);
        r12.lineToRelative(2.84f, -1.5f);
        r12.lineToRelative(1.65f, -3.71f);
        r12.lineToRelative(-0.51f, -1.32f);
        r12.lineTo(18.8f, 2.0f);
        r12.lineTo(22.0f, 3.43f);
        r12.lineTo(20.67f, 6.4f);
        r12.lineToRelative(-1.31f, 0.5f);
        r12.lineToRelative(-3.72f, 8.34f);
        r12.curveTo(20.49f, 15.87f, 24.0f, 17.5f, 24.0f, 17.5f);
        r12.close();
        r12.moveTo(15.02f, 12.96f);
        r12.lineToRelative(-1.52f, 0.8f);
        r12.lineToRelative(-1.75f, -0.92f);
        r12.lineToRelative(-0.71f, 2.17f);
        r12.curveTo(11.36f, 15.01f, 11.68f, 15.0f, 12.0f, 15.0f);
        r12.curveToRelative(0.71f, 0.0f, 1.4f, 0.03f, 2.07f, 0.08f);
        r12.lineTo(15.02f, 12.96f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _kayaking = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
