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

/* JADX INFO: compiled from: SafetyCheck.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_safetyCheck", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SafetyCheck", "Landroidx/compose/material/icons/Icons$Rounded;", "getSafetyCheck", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SafetyCheckKt {
    private static ImageVector _safetyCheck;

    static {
    }

    public static final ImageVector getSafetyCheck(Icons.Rounded r19) {
        ImageVector r0 = _safetyCheck;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SafetyCheck", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.3f, 2.26f);
        r12.lineToRelative(-6.0f, 2.25f);
        r12.curveTo(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        r12.verticalLineToRelative(4.7f);
        r12.curveToRelative(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        r12.curveToRelative(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        r12.curveToRelative(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        r12.verticalLineToRelative(-4.7f);
        r12.curveToRelative(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        r12.lineToRelative(-6.0f, -2.25f);
        r12.curveTo(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        r12.close();
        r12.moveTo(12.0f, 17.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        r12.reflectiveCurveToRelative(2.24f, -5.0f, 5.0f, -5.0f);
        r12.reflectiveCurveToRelative(5.0f, 2.24f, 5.0f, 5.0f);
        r12.reflectiveCurveTo(14.76f, 17.0f, 12.0f, 17.0f);
        r12.close();
        r12.moveTo(14.0f, 14.0f);
        r12.curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0.0f);
        r12.lineToRelative(-1.65f, -1.65f);
        r12.curveToRelative(-0.09f, -0.09f, -0.15f, -0.22f, -0.15f, -0.35f);
        r12.verticalLineTo(9.5f);
        r12.curveTo(11.5f, 9.22f, 11.72f, 9.0f, 12.0f, 9.0f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        r12.verticalLineToRelative(2.29f);
        r12.lineToRelative(1.5f, 1.5f);
        r12.curveTo(14.2f, 13.49f, 14.2f, 13.8f, 14.0f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _safetyCheck = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
