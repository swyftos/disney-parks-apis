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

/* JADX INFO: compiled from: DesktopAccessDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_desktopAccessDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DesktopAccessDisabled", "Landroidx/compose/material/icons/Icons$Outlined;", "getDesktopAccessDisabled", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DesktopAccessDisabledKt {
    private static ImageVector _desktopAccessDisabled;

    static {
    }

    public static final ImageVector getDesktopAccessDisabled(Icons.Outlined r19) {
        ImageVector r0 = _desktopAccessDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.DesktopAccessDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(1.41f, 1.69f);
        r12.lineTo(0.0f, 3.1f);
        r12.lineToRelative(1.0f, 0.99f);
        r12.verticalLineTo(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        r12.horizontalLineTo(10.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(0.9f);
        r12.lineToRelative(6.0f, 6.0f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(-20.9f, -20.9f);
        r12.close();
        r12.moveTo(2.99f, 16.0f);
        r12.verticalLineTo(6.09f);
        r12.lineTo(12.9f, 16.0f);
        r12.horizontalLineTo(2.99f);
        r12.close();
        r12.moveTo(4.55f, 2.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineTo(21.0f);
        r12.verticalLineToRelative(12.0f);
        r12.horizontalLineToRelative(-2.45f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineToRelative(0.44f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(4.55f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _desktopAccessDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
