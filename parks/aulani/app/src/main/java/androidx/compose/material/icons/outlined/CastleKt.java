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

/* JADX INFO: compiled from: Castle.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_castle", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Castle", "Landroidx/compose/material/icons/Icons$Outlined;", "getCastle", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CastleKt {
    private static ImageVector _castle;

    static {
    }

    public static final ImageVector getCastle(Icons.Outlined r19) {
        ImageVector r0 = _castle;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Castle", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(5.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(1.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        r12.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineTo(21.0f);
        r12.close();
        r12.moveTo(21.0f, 19.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        r12.reflectiveCurveToRelative(-4.0f, 1.79f, -4.0f, 4.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(19.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(9.0f, 9.0f);
        r2.horizontalLineToRelative(2.0f);
        r2.verticalLineToRelative(3.0f);
        r2.horizontalLineToRelative(-2.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r7 = VectorKt.getDefaultFillType();
        Brush r8 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r15 = StrokeCap.Companion.getButt-KaPHkGw();
        int r16 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r9 = new PathBuilder();
        r9.moveTo(13.0f, 9.0f);
        r9.horizontalLineToRelative(2.0f);
        r9.verticalLineToRelative(3.0f);
        r9.horizontalLineToRelative(-2.0f);
        r9.close();
        ImageVector r17 = ImageVector.Builder.addPath-oIyEayM$default(r1, r9.getNodes(), r7, "", r8, 1.0f, null, 1.0f, 1.0f, r15, r16, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _castle = r17;
        Intrinsics.checkNotNull(r17);
        return r17;
    }
}
