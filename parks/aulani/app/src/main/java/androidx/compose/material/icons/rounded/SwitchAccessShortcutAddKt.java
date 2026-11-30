package androidx.compose.material.icons.rounded;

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

/* JADX INFO: compiled from: SwitchAccessShortcutAdd.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_switchAccessShortcutAdd", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SwitchAccessShortcutAdd", "Landroidx/compose/material/icons/Icons$Rounded;", "getSwitchAccessShortcutAdd", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SwitchAccessShortcutAddKt {
    private static ImageVector _switchAccessShortcutAdd;

    static {
    }

    public static final ImageVector getSwitchAccessShortcutAdd(Icons.Rounded r19) {
        ImageVector r0 = _switchAccessShortcutAdd;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.SwitchAccessShortcutAdd", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(21.0f, 18.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(20.0f, 17.55f, 20.45f, 18.0f, 21.0f, 18.0f);
        r12.close();
        r12.moveTo(7.06f, 8.94f);
        r12.lineTo(5.0f, 8.0f);
        r12.lineToRelative(2.06f, -0.94f);
        r12.lineTo(8.0f, 5.0f);
        r12.lineToRelative(0.94f, 2.06f);
        r12.lineTo(11.0f, 8.0f);
        r12.lineTo(8.94f, 8.94f);
        r12.lineTo(8.0f, 11.0f);
        r12.lineTo(7.06f, 8.94f);
        r12.close();
        r12.moveTo(8.0f, 21.0f);
        r12.lineToRelative(0.94f, -2.06f);
        r12.lineTo(11.0f, 18.0f);
        r12.lineToRelative(-2.06f, -0.94f);
        r12.lineTo(8.0f, 15.0f);
        r12.lineToRelative(-0.94f, 2.06f);
        r12.lineTo(5.0f, 18.0f);
        r12.lineToRelative(2.06f, 0.94f);
        r12.lineTo(8.0f, 21.0f);
        r12.close();
        r12.moveTo(4.37f, 12.37f);
        r12.lineTo(3.0f, 13.0f);
        r12.lineToRelative(1.37f, 0.63f);
        r12.lineTo(5.0f, 15.0f);
        r12.lineToRelative(0.63f, -1.37f);
        r12.lineTo(7.0f, 13.0f);
        r12.lineToRelative(-1.37f, -0.63f);
        r12.lineTo(5.0f, 11.0f);
        r12.lineTo(4.37f, 12.37f);
        r12.close();
        r12.moveTo(19.0f, 20.41f);
        r12.curveToRelative(0.0f, 0.78f, -0.84f, 1.25f, -1.51f, 0.86f);
        r12.curveTo(14.21f, 19.36f, 12.0f, 15.79f, 12.0f, 12.0f);
        r12.curveToRelative(0.0f, -2.73f, 1.08f, -5.27f, 2.75f, -7.25f);
        r12.lineToRelative(-1.9f, -1.9f);
        r12.curveTo(12.54f, 2.54f, 12.76f, 2.0f, 13.21f, 2.0f);
        r12.horizontalLineToRelative(5.29f);
        r12.curveTo(18.78f, 2.0f, 19.0f, 2.22f, 19.0f, 2.5f);
        r12.verticalLineToRelative(5.29f);
        r12.curveToRelative(0.0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f);
        r12.lineToRelative(-1.97f, -1.97f);
        r12.curveTo(14.84f, 7.82f, 14.0f, 9.88f, 14.0f, 12.0f);
        r12.curveToRelative(0.0f, 3.13f, 1.86f, 6.01f, 4.51f, 7.55f);
        r12.curveTo(18.81f, 19.73f, 19.0f, 20.06f, 19.0f, 20.41f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _switchAccessShortcutAdd = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
