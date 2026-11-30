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

/* JADX INFO: compiled from: DryCleaning.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_dryCleaning", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DryCleaning", "Landroidx/compose/material/icons/Icons$Rounded;", "getDryCleaning", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DryCleaningKt {
    private static ImageVector _dryCleaning;

    static {
    }

    public static final ImageVector getDryCleaning(Icons.Rounded r19) {
        ImageVector r0 = _dryCleaning;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.DryCleaning", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(19.56f, 11.36f);
        r12.lineTo(13.0f, 8.44f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.reflectiveCurveToRelative(0.45f, -1.0f, 1.0f, -1.0f);
        r12.curveToRelative(0.38f, 0.0f, 0.72f, 0.22f, 0.88f, 0.53f);
        r12.curveTo(13.04f, 4.84f, 13.39f, 5.0f, 13.73f, 5.0f);
        r12.curveToRelative(0.74f, 0.0f, 1.26f, -0.79f, 0.91f, -1.44f);
        r12.curveToRelative(-0.6f, -1.1f, -1.86f, -1.78f, -3.24f, -1.51f);
        r12.curveToRelative(-1.17f, 0.23f, -2.12f, 1.2f, -2.34f, 2.37f);
        r12.curveTo(8.77f, 5.98f, 9.67f, 7.35f, 11.0f, 7.82f);
        r12.verticalLineToRelative(0.63f);
        r12.lineToRelative(-6.56f, 2.92f);
        r12.curveTo(3.56f, 11.75f, 3.0f, 12.62f, 3.0f, 13.57f);
        r12.verticalLineToRelative(0.01f);
        r12.curveTo(3.0f, 14.92f, 4.08f, 16.0f, 5.42f, 16.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(4.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(1.58f);
        r12.curveToRelative(1.34f, 0.0f, 2.42f, -1.08f, 2.42f, -2.42f);
        r12.verticalLineToRelative(-0.01f);
        r12.curveTo(21.0f, 12.62f, 20.44f, 11.75f, 19.56f, 11.36f);
        r12.close();
        r12.moveTo(18.58f, 14.0f);
        r12.horizontalLineToRelative(-1.86f);
        r12.curveToRelative(-0.35f, -0.6f, -0.98f, -1.0f, -1.72f, -1.0f);
        r12.horizontalLineTo(9.0f);
        r12.curveToRelative(-0.74f, 0.0f, -1.38f, 0.4f, -1.72f, 1.0f);
        r12.horizontalLineTo(5.42f);
        r12.curveToRelative(-0.46f, 0.0f, -0.58f, -0.65f, -0.17f, -0.81f);
        r12.lineToRelative(6.75f, -3.0f);
        r12.lineToRelative(6.75f, 3.0f);
        r12.curveTo(19.17f, 13.38f, 19.03f, 14.0f, 18.58f, 14.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _dryCleaning = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
