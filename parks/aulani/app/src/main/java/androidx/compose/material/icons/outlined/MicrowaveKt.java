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

/* JADX INFO: compiled from: Microwave.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_microwave", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Microwave", "Landroidx/compose/material/icons/Icons$Outlined;", "getMicrowave", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MicrowaveKt {
    private static ImageVector _microwave;

    static {
    }

    public static final ImageVector getMicrowave(Icons.Outlined r19) {
        ImageVector r0 = _microwave;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Microwave", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 4.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.curveTo(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        r12.close();
        r12.moveTo(4.0f, 6.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(20.0f, 18.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(18.0f);
        r12.close();
        r12.moveTo(19.0f, 9.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(18.0f, 13.0f);
        r12.lineTo(18.0f, 13.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(19.0f, 12.55f, 18.55f, 13.0f, 18.0f, 13.0f);
        r12.close();
        r12.moveTo(18.0f, 17.0f);
        r12.lineTo(18.0f, 17.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(0.0f);
        r12.curveTo(19.0f, 16.55f, 18.55f, 17.0f, 18.0f, 17.0f);
        r12.close();
        r12.moveTo(10.25f, 16.0f);
        r12.curveToRelative(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        r12.curveTo(8.13f, 15.12f, 7.94f, 15.0f, 7.75f, 15.0f);
        r12.curveToRelative(-0.37f, 0.0f, -0.8f, 0.41f, -0.95f, 0.61f);
        r12.lineToRelative(-1.42f, -1.42f);
        r12.curveTo(5.73f, 13.79f, 6.59f, 13.0f, 7.75f, 13.0f);
        r12.curveToRelative(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        r12.curveTo(9.87f, 13.88f, 10.07f, 14.0f, 10.25f, 14.0f);
        r12.curveToRelative(0.37f, 0.0f, 0.8f, -0.41f, 0.95f, -0.61f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.curveTo(12.26f, 15.21f, 11.41f, 16.0f, 10.25f, 16.0f);
        r12.close();
        r12.moveTo(10.25f, 11.0f);
        r12.curveToRelative(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        r12.curveTo(8.13f, 10.12f, 7.94f, 10.0f, 7.75f, 10.0f);
        r12.curveToRelative(-0.37f, 0.0f, -0.8f, 0.41f, -0.95f, 0.61f);
        r12.lineTo(5.37f, 9.19f);
        r12.curveTo(5.73f, 8.79f, 6.59f, 8.0f, 7.75f, 8.0f);
        r12.curveToRelative(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        r12.curveTo(9.87f, 8.88f, 10.07f, 9.0f, 10.25f, 9.0f);
        r12.curveToRelative(0.37f, 0.0f, 0.8f, -0.41f, 0.95f, -0.61f);
        r12.lineToRelative(1.42f, 1.42f);
        r12.curveTo(12.26f, 10.21f, 11.41f, 11.0f, 10.25f, 11.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _microwave = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
