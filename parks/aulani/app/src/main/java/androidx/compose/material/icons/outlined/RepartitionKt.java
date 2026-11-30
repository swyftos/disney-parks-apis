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

/* JADX INFO: compiled from: Repartition.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_repartition", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Repartition", "Landroidx/compose/material/icons/Icons$Outlined;", "getRepartition", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RepartitionKt {
    private static ImageVector _repartition;

    static {
    }

    public static final ImageVector getRepartition(Icons.Outlined r23) {
        ImageVector r0 = _repartition;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Repartition", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(3.0f, 21.0f);
        r2.horizontalLineToRelative(18.0f);
        r2.verticalLineToRelative(-6.0f);
        r2.horizontalLineTo(3.0f);
        r2.verticalLineTo(21.0f);
        r2.close();
        r2.moveTo(10.33f, 19.0f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineToRelative(3.33f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(10.33f);
        r2.close();
        r2.moveTo(19.0f, 19.0f);
        r2.horizontalLineToRelative(-3.33f);
        r2.verticalLineToRelative(-2.0f);
        r2.horizontalLineTo(19.0f);
        r2.verticalLineTo(19.0f);
        r2.close();
        r2.moveTo(5.0f, 17.0f);
        r2.horizontalLineToRelative(3.33f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineTo(5.0f);
        r2.verticalLineTo(17.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(6.0f, 10.0f);
        r14.lineToRelative(1.42f, -1.42f);
        r14.lineTo(5.83f, 7.0f);
        r14.horizontalLineTo(17.0f);
        r14.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r14.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
        r14.horizontalLineTo(3.0f);
        r14.verticalLineToRelative(2.0f);
        r14.horizontalLineToRelative(14.0f);
        r14.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r14.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
        r14.horizontalLineTo(5.83f);
        r14.lineToRelative(1.59f, -1.59f);
        r14.lineTo(6.0f, 2.0f);
        r14.lineTo(2.0f, 6.0f);
        r14.lineTo(6.0f, 10.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _repartition = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
