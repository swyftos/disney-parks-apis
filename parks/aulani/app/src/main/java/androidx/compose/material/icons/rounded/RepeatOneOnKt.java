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

/* JADX INFO: compiled from: RepeatOneOn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_repeatOneOn", "Landroidx/compose/ui/graphics/vector/ImageVector;", "RepeatOneOn", "Landroidx/compose/material/icons/Icons$Rounded;", "getRepeatOneOn", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RepeatOneOnKt {
    private static ImageVector _repeatOneOn;

    static {
    }

    public static final ImageVector getRepeatOneOn(Icons.Rounded r19) {
        ImageVector r0 = _repeatOneOn;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.RepeatOneOn", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 1.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveTo(1.9f, 1.0f, 1.0f, 1.9f, 1.0f, 3.0f);
        r12.verticalLineToRelative(18.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(18.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(3.0f);
        r12.curveTo(23.0f, 1.9f, 22.1f, 1.0f, 21.0f, 1.0f);
        r12.close();
        r12.moveTo(19.0f, 18.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(1.79f);
        r12.curveToRelative(0.0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.36f);
        r12.lineToRelative(-2.79f, -2.79f);
        r12.curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0.0f, -0.71f);
        r12.lineToRelative(2.79f, -2.79f);
        r12.curveTo(6.46f, 14.54f, 7.0f, 14.76f, 7.0f, 15.21f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(10.75f, 10.5f);
        r12.curveToRelative(-0.41f, 0.0f, -0.75f, -0.34f, -0.75f, -0.75f);
        r12.reflectiveCurveTo(10.34f, 9.0f, 10.75f, 9.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.curveTo(12.66f, 9.0f, 13.0f, 9.34f, 13.0f, 9.75f);
        r12.verticalLineToRelative(4.5f);
        r12.curveToRelative(0.0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f);
        r12.reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f);
        r12.verticalLineTo(10.5f);
        r12.horizontalLineTo(10.75f);
        r12.close();
        r12.moveTo(20.64f, 6.35f);
        r12.lineToRelative(-2.79f, 2.79f);
        r12.curveTo(17.54f, 9.46f, 17.0f, 9.24f, 17.0f, 8.79f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(3.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(11.0f);
        r12.verticalLineTo(3.21f);
        r12.curveToRelative(0.0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.36f);
        r12.lineToRelative(2.79f, 2.79f);
        r12.curveTo(20.84f, 5.84f, 20.84f, 6.15f, 20.64f, 6.35f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _repeatOneOn = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
