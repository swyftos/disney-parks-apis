package androidx.compose.material.icons.rounded;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsUgc.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_mapsUgc", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MapsUgc", "Landroidx/compose/material/icons/Icons$Rounded;", "getMapsUgc", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MapsUgcKt {
    private static ImageVector _mapsUgc;

    static {
    }

    public static final ImageVector getMapsUgc(Icons.Rounded r19) {
        ImageVector r0 = _mapsUgc;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MapsUgc", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 4.0f);
        r12.curveToRelative(4.97f, 0.0f, 8.9f, 4.56f, 7.82f, 9.72f);
        r12.curveToRelative(-0.68f, 3.23f, -3.4f, 5.74f, -6.67f, 6.2f);
        r12.curveToRelative(-1.59f, 0.22f, -3.14f, -0.01f, -4.58f, -0.7f);
        r12.curveToRelative(-0.27f, -0.13f, -0.56f, -0.19f, -0.86f, -0.19f);
        r12.curveToRelative(-0.19f, 0.0f, -0.38f, 0.03f, -0.56f, 0.08f);
        r12.lineToRelative(-2.31f, 0.68f);
        r12.curveToRelative(-0.38f, 0.11f, -0.74f, -0.24f, -0.63f, -0.63f);
        r12.lineToRelative(0.7f, -2.39f);
        r12.curveToRelative(0.13f, -0.45f, 0.07f, -0.92f, -0.14f, -1.35f);
        r12.curveTo(4.26f, 14.34f, 4.0f, 13.18f, 4.0f, 12.0f);
        r12.curveTo(4.0f, 7.59f, 7.59f, 4.0f, 12.0f, 4.0f);
        r12.moveTo(12.0f, 2.0f);
        r12.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 1.54f, 0.36f, 2.98f, 0.97f, 4.29f);
        r12.lineToRelative(-1.46f, 4.96f);
        r12.curveTo(1.29f, 22.0f, 2.0f, 22.71f, 2.76f, 22.48f);
        r12.lineToRelative(4.96f, -1.46f);
        r12.curveToRelative(1.66f, 0.79f, 3.56f, 1.15f, 5.58f, 0.89f);
        r12.curveToRelative(4.56f, -0.59f, 8.21f, -4.35f, 8.66f, -8.92f);
        r12.curveTo(22.53f, 7.03f, 17.85f, 2.0f, 12.0f, 2.0f);
        r12.lineTo(12.0f, 2.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = PathFillType.Companion.getEvenOdd-Rg-k1Os();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 8.0f);
        r15.lineTo(12.0f, 8.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineTo(9.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r15.horizontalLineToRelative(0.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r15.verticalLineToRelative(0.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineTo(9.0f);
        r15.curveTo(13.0f, 8.45f, 12.55f, 8.0f, 12.0f, 8.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _mapsUgc = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
