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

/* JADX INFO: compiled from: PhoneLocked.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_phoneLocked", "Landroidx/compose/ui/graphics/vector/ImageVector;", "PhoneLocked", "Landroidx/compose/material/icons/Icons$Outlined;", "getPhoneLocked", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PhoneLockedKt {
    private static ImageVector _phoneLocked;

    static {
    }

    public static final ImageVector getPhoneLocked(Icons.Outlined r19) {
        ImageVector r0 = _phoneLocked;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.PhoneLocked", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 5.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(5.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(19.0f, 5.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(5.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(20.2f, 14.87f);
        r15.lineToRelative(-3.67f, -0.73f);
        r15.curveToRelative(-0.5f, -0.1f, -0.83f, 0.2f, -0.9f, 0.27f);
        r15.lineToRelative(-2.52f, 2.5f);
        r15.curveToRelative(-2.5f, -1.43f, -4.57f, -3.5f, -6.0f, -6.0f);
        r15.lineToRelative(2.5f, -2.52f);
        r15.curveToRelative(0.23f, -0.24f, 0.33f, -0.57f, 0.27f, -0.9f);
        r15.lineTo(9.13f, 3.8f);
        r15.curveTo(9.04f, 3.34f, 8.63f, 3.0f, 8.15f, 3.0f);
        r15.lineTo(4.0f, 3.0f);
        r15.curveTo(3.44f, 3.0f, 2.97f, 3.47f, 3.0f, 4.03f);
        r15.curveTo(3.17f, 6.92f, 4.05f, 9.63f, 5.43f, 12.0f);
        r15.curveToRelative(1.58f, 2.73f, 3.85f, 4.99f, 6.57f, 6.57f);
        r15.curveToRelative(2.37f, 1.37f, 5.08f, 2.26f, 7.97f, 2.43f);
        r15.curveToRelative(0.55f, 0.03f, 1.03f, -0.43f, 1.03f, -1.0f);
        r15.verticalLineToRelative(-4.15f);
        r15.curveTo(21.0f, 15.37f, 20.66f, 14.96f, 20.2f, 14.87f);
        r15.close();
        r15.moveTo(5.1f, 5.0f);
        r15.horizontalLineToRelative(2.23f);
        r15.lineTo(7.8f, 7.35f);
        r15.lineTo(6.17f, 9.0f);
        r15.curveTo(5.63f, 7.7f, 5.27f, 6.37f, 5.1f, 5.0f);
        r15.close();
        r15.moveTo(19.0f, 18.9f);
        r15.curveToRelative(-1.37f, -0.18f, -2.7f, -0.53f, -4.0f, -1.07f);
        r15.lineToRelative(1.65f, -1.63f);
        r15.lineTo(19.0f, 16.67f);
        r15.verticalLineTo(18.9f);
        r15.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _phoneLocked = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
