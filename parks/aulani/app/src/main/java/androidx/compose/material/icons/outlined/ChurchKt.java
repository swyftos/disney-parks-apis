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

/* JADX INFO: compiled from: Church.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_church", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Church", "Landroidx/compose/material/icons/Icons$Outlined;", "getChurch", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ChurchKt {
    private static ImageVector _church;

    static {
    }

    public static final ImageVector getChurch(Icons.Outlined r20) {
        ImageVector r0 = _church;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Church", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 12.22f);
        r12.verticalLineTo(9.0f);
        r12.lineToRelative(-5.0f, -2.5f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(1.5f);
        r12.lineTo(6.0f, 9.0f);
        r12.verticalLineToRelative(3.22f);
        r12.lineTo(2.0f, 14.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.reflectiveCurveToRelative(1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.verticalLineToRelative(-8.0f);
        r12.lineTo(18.0f, 12.22f);
        r12.close();
        r12.moveTo(20.0f, 20.0f);
        r12.horizontalLineToRelative(-5.0f);
        r12.verticalLineToRelative(-2.04f);
        r12.curveToRelative(0.0f, -1.69f, -1.35f, -3.06f, -3.0f, -3.06f);
        r12.curveToRelative(-1.65f, 0.0f, -3.0f, 1.37f, -3.0f, 3.06f);
        r12.verticalLineTo(20.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(-4.79f);
        r12.lineToRelative(4.0f, -1.81f);
        r12.verticalLineToRelative(-3.35f);
        r12.lineTo(12.0f, 8.0f);
        r12.lineToRelative(4.0f, 2.04f);
        r12.verticalLineToRelative(3.35f);
        r12.lineToRelative(4.0f, 1.81f);
        r12.verticalLineTo(20.0f);
        r12.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r13 = StrokeCap.Companion.getButt-KaPHkGw();
        int r14 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r15 = new PathBuilder();
        r15.moveTo(12.0f, 12.0f);
        r15.moveToRelative(-1.5f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f);
        r15.arcToRelative(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f);
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r15.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r13, r14, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _church = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
