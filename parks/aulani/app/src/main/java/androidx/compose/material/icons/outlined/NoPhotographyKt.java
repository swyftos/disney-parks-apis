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

/* JADX INFO: compiled from: NoPhotography.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noPhotography", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoPhotography", "Landroidx/compose/material/icons/Icons$Outlined;", "getNoPhotography", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoPhotographyKt {
    private static ImageVector _noPhotography;

    static {
    }

    public static final ImageVector getNoPhotography(Icons.Outlined r19) {
        ImageVector r0 = _noPhotography;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.NoPhotography", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.9f, 6.07f);
        r12.lineTo(7.48f, 4.66f);
        r12.lineTo(9.0f, 3.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.lineToRelative(1.83f, 2.0f);
        r12.horizontalLineTo(20.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(12.0f);
        r12.curveToRelative(0.0f, 0.05f, -0.01f, 0.1f, -0.02f, 0.16f);
        r12.lineTo(20.0f, 17.17f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(-4.05f);
        r12.lineToRelative(-1.83f, -2.0f);
        r12.horizontalLineTo(9.88f);
        r12.lineTo(8.9f, 6.07f);
        r12.close();
        r12.moveTo(20.49f, 23.31f);
        r12.lineTo(18.17f, 21.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r12.verticalLineTo(7.0f);
        r12.curveToRelative(0.0f, -0.59f, 0.27f, -1.12f, 0.68f, -1.49f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.lineTo(2.1f, 2.1f);
        r12.lineToRelative(19.8f, 19.8f);
        r12.lineTo(20.49f, 23.31f);
        r12.close();
        r12.moveTo(9.19f, 12.02f);
        r12.curveTo(9.08f, 12.33f, 9.0f, 12.65f, 9.0f, 13.0f);
        r12.curveToRelative(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        r12.curveToRelative(0.35f, 0.0f, 0.67f, -0.08f, 0.98f, -0.19f);
        r12.lineTo(9.19f, 12.02f);
        r12.close();
        r12.moveTo(16.17f, 19.0f);
        r12.lineToRelative(-1.68f, -1.68f);
        r12.curveTo(13.76f, 17.75f, 12.91f, 18.0f, 12.0f, 18.0f);
        r12.curveToRelative(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        r12.curveToRelative(0.0f, -0.91f, 0.25f, -1.76f, 0.68f, -2.49f);
        r12.lineTo(4.17f, 7.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineTo(16.17f);
        r12.close();
        r12.moveTo(14.81f, 11.98f);
        r12.lineToRelative(2.07f, 2.07f);
        r12.curveTo(16.96f, 13.71f, 17.0f, 13.36f, 17.0f, 13.0f);
        r12.curveToRelative(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        r12.curveToRelative(-0.36f, 0.0f, -0.71f, 0.04f, -1.06f, 0.12f);
        r12.lineToRelative(2.07f, 2.07f);
        r12.curveTo(13.85f, 10.49f, 14.51f, 11.15f, 14.81f, 11.98f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noPhotography = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
