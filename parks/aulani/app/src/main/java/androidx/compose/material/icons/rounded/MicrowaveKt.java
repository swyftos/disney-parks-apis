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

/* JADX INFO: compiled from: Microwave.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_microwave", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Microwave", "Landroidx/compose/material/icons/Icons$Rounded;", "getMicrowave", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MicrowaveKt {
    private static ImageVector _microwave;

    static {
    }

    public static final ImageVector getMicrowave(Icons.Rounded r19) {
        ImageVector r0 = _microwave;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Microwave", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(6.15f, 9.97f);
        r12.lineTo(6.15f, 9.97f);
        r12.curveTo(5.69f, 9.51f, 5.77f, 8.73f, 6.33f, 8.4f);
        r12.curveTo(6.73f, 8.18f, 7.21f, 8.0f, 7.75f, 8.0f);
        r12.curveToRelative(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        r12.curveTo(9.87f, 8.88f, 10.07f, 9.0f, 10.25f, 9.0f);
        r12.curveToRelative(0.13f, 0.0f, 0.26f, -0.05f, 0.39f, -0.12f);
        r12.curveToRelative(0.39f, -0.22f, 0.88f, -0.16f, 1.2f, 0.16f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.46f, 0.46f, 0.38f, 1.24f, -0.18f, 1.56f);
        r12.curveToRelative(-0.39f, 0.23f, -0.87f, 0.4f, -1.41f, 0.4f);
        r12.curveToRelative(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        r12.curveTo(8.13f, 10.12f, 7.94f, 10.0f, 7.75f, 10.0f);
        r12.curveToRelative(-0.13f, 0.0f, -0.26f, 0.05f, -0.39f, 0.12f);
        r12.curveTo(6.96f, 10.35f, 6.47f, 10.28f, 6.15f, 9.97f);
        r12.close();
        r12.moveTo(7.75f, 15.0f);
        r12.curveToRelative(0.19f, 0.0f, 0.38f, 0.12f, 0.71f, 0.34f);
        r12.curveToRelative(0.42f, 0.28f, 1.0f, 0.66f, 1.79f, 0.66f);
        r12.curveToRelative(0.54f, 0.0f, 1.02f, -0.17f, 1.41f, -0.4f);
        r12.curveToRelative(0.56f, -0.32f, 0.64f, -1.1f, 0.18f, -1.56f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(-0.32f, -0.32f, -0.81f, -0.38f, -1.2f, -0.16f);
        r12.curveTo(10.51f, 13.95f, 10.38f, 14.0f, 10.25f, 14.0f);
        r12.curveToRelative(-0.18f, 0.0f, -0.38f, -0.12f, -0.69f, -0.33f);
        r12.curveTo(9.14f, 13.39f, 8.55f, 13.0f, 7.75f, 13.0f);
        r12.curveToRelative(-0.54f, 0.0f, -1.02f, 0.18f, -1.42f, 0.4f);
        r12.curveToRelative(-0.56f, 0.33f, -0.64f, 1.11f, -0.18f, 1.56f);
        r12.lineToRelative(0.0f, 0.0f);
        r12.curveToRelative(0.32f, 0.32f, 0.81f, 0.38f, 1.2f, 0.16f);
        r12.curveTo(7.49f, 15.05f, 7.62f, 15.0f, 7.75f, 15.0f);
        r12.close();
        r12.moveTo(22.0f, 6.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(6.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveTo(21.1f, 4.0f, 22.0f, 4.9f, 22.0f, 6.0f);
        r12.close();
        r12.moveTo(14.0f, 6.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(6.0f);
        r12.close();
        r12.moveTo(19.0f, 16.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.curveTo(18.55f, 17.0f, 19.0f, 16.55f, 19.0f, 16.0f);
        r12.close();
        r12.moveTo(19.0f, 12.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.curveTo(18.55f, 13.0f, 19.0f, 12.55f, 19.0f, 12.0f);
        r12.close();
        r12.moveTo(19.0f, 7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _microwave = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
