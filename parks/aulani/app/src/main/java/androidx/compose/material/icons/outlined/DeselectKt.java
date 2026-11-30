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

/* JADX INFO: compiled from: Deselect.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_deselect", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Deselect", "Landroidx/compose/material/icons/Icons$Outlined;", "getDeselect", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DeselectKt {
    private static ImageVector _deselect;

    static {
    }

    public static final ImageVector getDeselect(Icons.Outlined r20) {
        ImageVector r0 = _deselect;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Deselect", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(3.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        r12.moveTo(7.0f, 21.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(13.0f, 3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.close();
        r12.moveTo(19.0f, 3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.curveTo(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        r12.close();
        r12.moveTo(5.0f, 21.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(3.0f);
        r12.curveTo(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
        r12.close();
        r12.moveTo(3.0f, 17.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineTo(17.0f);
        r12.close();
        r12.moveTo(11.0f, 21.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(21.0f);
        r12.close();
        r12.moveTo(19.0f, 13.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(13.0f);
        r12.close();
        r12.moveTo(19.0f, 9.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(9.0f);
        r12.close();
        r12.moveTo(15.0f, 5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(5.0f);
        r12.close();
        r12.moveTo(7.83f, 5.0f);
        r12.lineTo(7.0f, 4.17f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(7.83f);
        r12.close();
        r12.moveTo(19.83f, 17.0f);
        r12.lineTo(19.0f, 16.17f);
        r12.verticalLineTo(15.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(19.83f);
        r12.close();
        r12.moveTo(21.19f, 21.19f);
        r12.lineTo(2.81f, 2.81f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineTo(4.17f, 7.0f);
        r12.horizontalLineTo(3.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(7.83f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineToRelative(7.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(15.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-1.17f);
        r12.lineToRelative(2.78f, 2.78f);
        r12.lineTo(21.19f, 21.19f);
        r12.close();
        r12.moveTo(9.0f, 15.0f);
        r12.verticalLineToRelative(-3.17f);
        r12.lineTo(12.17f, 15.0f);
        r12.horizontalLineTo(9.0f);
        r12.close();
        r12.moveTo(15.0f, 12.17f);
        r12.verticalLineTo(9.0f);
        r12.horizontalLineToRelative(-3.17f);
        r12.lineToRelative(-2.0f, -2.0f);
        r12.horizontalLineTo(17.0f);
        r12.verticalLineToRelative(7.17f);
        r12.lineTo(15.0f, 12.17f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _deselect = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
