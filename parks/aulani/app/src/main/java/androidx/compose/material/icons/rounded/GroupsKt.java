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

/* JADX INFO: compiled from: Groups.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_groups", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Groups", "Landroidx/compose/material/icons/Icons$Rounded;", "getGroups", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GroupsKt {
    private static ImageVector _groups;

    static {
    }

    public static final ImageVector getGroups(Icons.Rounded r19) {
        ImageVector r0 = _groups;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Groups", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(12.0f, 12.75f);
        r12.curveToRelative(1.63f, 0.0f, 3.07f, 0.39f, 4.24f, 0.9f);
        r12.curveToRelative(1.08f, 0.48f, 1.76f, 1.56f, 1.76f, 2.73f);
        r12.lineTo(18.0f, 17.0f);
        r12.curveToRelative(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineTo(7.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r12.lineToRelative(0.0f, -0.61f);
        r12.curveToRelative(0.0f, -1.18f, 0.68f, -2.26f, 1.76f, -2.73f);
        r12.curveTo(8.93f, 13.14f, 10.37f, 12.75f, 12.0f, 12.75f);
        r12.close();
        r12.moveTo(4.0f, 13.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.curveTo(2.0f, 12.1f, 2.9f, 13.0f, 4.0f, 13.0f);
        r12.close();
        r12.moveTo(5.13f, 14.1f);
        r12.curveTo(4.76f, 14.04f, 4.39f, 14.0f, 4.0f, 14.0f);
        r12.curveToRelative(-0.99f, 0.0f, -1.93f, 0.21f, -2.78f, 0.58f);
        r12.curveTo(0.48f, 14.9f, 0.0f, 15.62f, 0.0f, 16.43f);
        r12.lineTo(0.0f, 17.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.lineToRelative(3.5f, 0.0f);
        r12.verticalLineToRelative(-1.61f);
        r12.curveTo(4.5f, 15.56f, 4.73f, 14.78f, 5.13f, 14.1f);
        r12.close();
        r12.moveTo(20.0f, 13.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.reflectiveCurveToRelative(-2.0f, 0.9f, -2.0f, 2.0f);
        r12.curveTo(18.0f, 12.1f, 18.9f, 13.0f, 20.0f, 13.0f);
        r12.close();
        r12.moveTo(24.0f, 16.43f);
        r12.curveToRelative(0.0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
        r12.curveTo(21.93f, 14.21f, 20.99f, 14.0f, 20.0f, 14.0f);
        r12.curveToRelative(-0.39f, 0.0f, -0.76f, 0.04f, -1.13f, 0.1f);
        r12.curveToRelative(0.4f, 0.68f, 0.63f, 1.46f, 0.63f, 2.29f);
        r12.verticalLineTo(18.0f);
        r12.lineToRelative(3.5f, 0.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        r12.lineTo(24.0f, 16.43f);
        r12.close();
        r12.moveTo(12.0f, 6.0f);
        r12.curveToRelative(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        r12.curveToRelative(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(-3.0f, -1.34f, -3.0f, -3.0f);
        r12.curveTo(9.0f, 7.34f, 10.34f, 6.0f, 12.0f, 6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _groups = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
