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

/* JADX INFO: compiled from: Curtains.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_curtains", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Curtains", "Landroidx/compose/material/icons/Icons$Outlined;", "getCurtains", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CurtainsKt {
    private static ImageVector _curtains;

    static {
    }

    public static final ImageVector getCurtains(Icons.Outlined r19) {
        ImageVector r0 = _curtains;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Curtains", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(20.0f, 19.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.horizontalLineTo(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(20.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineTo(20.0f);
        r12.close();
        r12.moveTo(18.0f, 10.86f);
        r12.curveToRelative(-2.05f, -0.58f, -3.64f, -2.93f, -3.94f, -5.86f);
        r12.horizontalLineTo(18.0f);
        r12.verticalLineTo(10.86f);
        r12.close();
        r12.moveTo(15.81f, 12.0f);
        r12.curveToRelative(-2.04f, 1.35f, -3.5f, 3.94f, -3.76f, 7.0f);
        r12.horizontalLineToRelative(-0.09f);
        r12.curveToRelative(-0.26f, -3.06f, -1.72f, -5.65f, -3.76f, -7.0f);
        r12.curveToRelative(2.04f, -1.35f, 3.5f, -3.94f, 3.76f, -7.0f);
        r12.horizontalLineToRelative(0.09f);
        r12.curveTo(12.31f, 8.06f, 13.77f, 10.65f, 15.81f, 12.0f);
        r12.close();
        r12.moveTo(9.94f, 5.0f);
        r12.curveTo(9.64f, 7.93f, 8.05f, 10.27f, 6.0f, 10.86f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineTo(9.94f);
        r12.close();
        r12.moveTo(6.0f, 13.14f);
        r12.curveToRelative(2.05f, 0.58f, 3.64f, 2.93f, 3.94f, 5.86f);
        r12.horizontalLineTo(6.0f);
        r12.verticalLineTo(13.14f);
        r12.close();
        r12.moveTo(14.06f, 19.0f);
        r12.curveToRelative(0.3f, -2.93f, 1.89f, -5.27f, 3.94f, -5.86f);
        r12.verticalLineTo(19.0f);
        r12.horizontalLineTo(14.06f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _curtains = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
