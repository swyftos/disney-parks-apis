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

/* JADX INFO: compiled from: Mosque.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_mosque", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Mosque", "Landroidx/compose/material/icons/Icons$Outlined;", "getMosque", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MosqueKt {
    private static ImageVector _mosque;

    static {
    }

    public static final ImageVector getMosque(Icons.Outlined r19) {
        ImageVector r0 = _mosque;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Mosque", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(24.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.1f, -2.0f, -3.0f, -2.0f, -3.0f);
        r12.reflectiveCurveToRelative(-2.0f, 1.9f, -2.0f, 3.0f);
        r12.curveToRelative(0.0f, 0.74f, 0.4f, 1.38f, 1.0f, 1.72f);
        r12.verticalLineTo(13.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -0.95f, -0.66f, -1.74f, -1.55f, -1.94f);
        r12.curveTo(17.79f, 8.48f, 18.0f, 7.81f, 18.0f, 7.09f);
        r12.curveToRelative(0.0f, -1.31f, -0.65f, -2.53f, -1.74f, -3.25f);
        r12.lineTo(12.0f, 1.0f);
        r12.lineTo(7.74f, 3.84f);
        r12.curveTo(6.65f, 4.56f, 6.0f, 5.78f, 6.0f, 7.09f);
        r12.curveToRelative(0.0f, 0.72f, 0.21f, 1.39f, 0.55f, 1.96f);
        r12.curveTo(5.66f, 9.26f, 5.0f, 10.05f, 5.0f, 11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(8.72f);
        r12.curveTo(3.6f, 8.38f, 4.0f, 7.74f, 4.0f, 7.0f);
        r12.curveToRelative(0.0f, -1.1f, -2.0f, -3.0f, -2.0f, -3.0f);
        r12.reflectiveCurveTo(0.0f, 5.9f, 0.0f, 7.0f);
        r12.curveToRelative(0.0f, 0.74f, 0.4f, 1.38f, 1.0f, 1.72f);
        r12.verticalLineTo(21.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineTo(8.72f);
        r12.curveTo(23.6f, 8.38f, 24.0f, 7.74f, 24.0f, 7.0f);
        r12.close();
        r12.moveTo(8.85f, 5.5f);
        r12.lineTo(12.0f, 3.4f);
        r12.lineToRelative(3.15f, 2.1f);
        r12.curveTo(15.68f, 5.86f, 16.0f, 6.45f, 16.0f, 7.09f);
        r12.curveTo(16.0f, 8.14f, 15.14f, 9.0f, 14.09f, 9.0f);
        r12.horizontalLineTo(9.91f);
        r12.curveTo(8.86f, 9.0f, 8.0f, 8.14f, 8.0f, 7.09f);
        r12.curveTo(8.0f, 6.45f, 8.32f, 5.86f, 8.85f, 5.5f);
        r12.close();
        r12.moveTo(21.0f, 19.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.curveToRelative(0.0f, -1.65f, -1.35f, -3.0f, -3.0f, -3.0f);
        r12.curveToRelative(-1.65f, 0.0f, -3.0f, 1.35f, -3.0f, 3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _mosque = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
