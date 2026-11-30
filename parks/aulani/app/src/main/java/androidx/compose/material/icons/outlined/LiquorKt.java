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

/* JADX INFO: compiled from: Liquor.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_liquor", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Liquor", "Landroidx/compose/material/icons/Icons$Outlined;", "getLiquor", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LiquorKt {
    private static ImageVector _liquor;

    static {
    }

    public static final ImageVector getLiquor(Icons.Outlined r19) {
        ImageVector r0 = _liquor;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Liquor", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 14.0f);
        r12.curveToRelative(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(-3.18f);
        r12.curveTo(8.16f, 16.4f, 9.0f, 15.3f, 9.0f, 14.0f);
        r12.verticalLineTo(6.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(5.0f, 8.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineTo(8.0f);
        r12.close();
        r12.moveTo(5.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-1.0f, -0.45f, -1.0f, -1.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.64f, 8.54f);
        r15.lineToRelative(-0.96f, -0.32f);
        r15.curveTo(19.27f, 8.08f, 19.0f, 7.7f, 19.0f, 7.27f);
        r15.verticalLineTo(3.0f);
        r15.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r15.verticalLineToRelative(4.28f);
        r15.curveToRelative(0.0f, 0.43f, -0.27f, 0.81f, -0.68f, 0.95f);
        r15.lineToRelative(-0.96f, 0.32f);
        r15.curveTo(11.55f, 8.83f, 11.0f, 9.59f, 11.0f, 10.45f);
        r15.verticalLineTo(20.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(7.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineToRelative(-9.56f);
        r15.curveTo(22.0f, 9.58f, 21.45f, 8.82f, 20.64f, 8.54f);
        r15.close();
        r15.moveTo(16.0f, 4.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(1.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineTo(4.0f);
        r15.close();
        r15.moveTo(20.0f, 20.0f);
        r15.horizontalLineToRelative(-7.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(7.0f);
        r15.verticalLineTo(20.0f);
        r15.close();
        r15.moveTo(20.0f, 16.0f);
        r15.horizontalLineToRelative(-7.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(7.0f);
        r15.verticalLineTo(16.0f);
        r15.close();
        r15.moveTo(20.0f, 12.0f);
        r15.horizontalLineToRelative(-7.0f);
        r15.verticalLineToRelative(-1.56f);
        r15.lineToRelative(0.95f, -0.32f);
        r15.curveTo(15.18f, 9.72f, 16.0f, 8.57f, 16.0f, 7.28f);
        r15.verticalLineTo(7.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(0.28f);
        r15.curveToRelative(0.0f, 1.29f, 0.82f, 2.44f, 2.05f, 2.85f);
        r15.lineTo(20.0f, 10.44f);
        r15.verticalLineTo(12.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _liquor = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
