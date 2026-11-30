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

/* JADX INFO: compiled from: FireHydrantAlt.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_fireHydrantAlt", "Landroidx/compose/ui/graphics/vector/ImageVector;", "FireHydrantAlt", "Landroidx/compose/material/icons/Icons$Outlined;", "getFireHydrantAlt", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FireHydrantAltKt {
    private static ImageVector _fireHydrantAlt;

    static {
    }

    public static final ImageVector getFireHydrantAlt(Icons.Outlined r19) {
        ImageVector r0 = _fireHydrantAlt;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.FireHydrantAlt", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 10.5f);
        r12.curveToRelative(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        r12.reflectiveCurveToRelative(1.57f, 3.5f, 3.5f, 3.5f);
        r12.reflectiveCurveToRelative(3.5f, -1.57f, 3.5f, -3.5f);
        r12.reflectiveCurveTo(13.93f, 10.5f, 12.0f, 10.5f);
        r12.close();
        r12.moveTo(12.0f, 15.5f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(12.83f, 15.5f, 12.0f, 15.5f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(19.0f, 11.0f);
        r15.horizontalLineToRelative(-1.0f);
        r15.verticalLineTo(8.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineTo(6.0f);
        r15.horizontalLineToRelative(-2.35f);
        r15.curveTo(16.83f, 3.67f, 14.61f, 2.0f, 12.0f, 2.0f);
        r15.reflectiveCurveTo(7.17f, 3.67f, 6.35f, 6.0f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(2.0f);
        r15.verticalLineToRelative(3.0f);
        r15.horizontalLineTo(5.0f);
        r15.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r15.verticalLineToRelative(2.0f);
        r15.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.verticalLineToRelative(3.0f);
        r15.horizontalLineTo(4.0f);
        r15.verticalLineToRelative(2.0f);
        r15.horizontalLineToRelative(16.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(-2.0f);
        r15.verticalLineToRelative(-3.0f);
        r15.horizontalLineToRelative(1.0f);
        r15.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.curveTo(21.0f, 11.9f, 20.1f, 11.0f, 19.0f, 11.0f);
        r15.close();
        r15.moveTo(12.0f, 4.0f);
        r15.curveToRelative(1.47f, 0.0f, 2.75f, 0.81f, 3.44f, 2.0f);
        r15.horizontalLineTo(8.56f);
        r15.curveTo(9.25f, 4.81f, 10.53f, 4.0f, 12.0f, 4.0f);
        r15.close();
        r15.moveTo(19.0f, 15.0f);
        r15.horizontalLineToRelative(-3.0f);
        r15.verticalLineToRelative(5.0f);
        r15.horizontalLineTo(8.0f);
        r15.verticalLineToRelative(-5.0f);
        r15.horizontalLineTo(5.0f);
        r15.verticalLineToRelative(-2.0f);
        r15.horizontalLineToRelative(3.0f);
        r15.verticalLineTo(8.0f);
        r15.horizontalLineToRelative(8.0f);
        r15.verticalLineToRelative(5.0f);
        r15.horizontalLineToRelative(3.0f);
        r15.verticalLineTo(15.0f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _fireHydrantAlt = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
