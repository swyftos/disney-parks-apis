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

/* JADX INFO: compiled from: GroupRemove.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_groupRemove", "Landroidx/compose/ui/graphics/vector/ImageVector;", "GroupRemove", "Landroidx/compose/material/icons/Icons$Rounded;", "getGroupRemove", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GroupRemoveKt {
    private static ImageVector _groupRemove;

    static {
    }

    public static final ImageVector getGroupRemove(Icons.Rounded r19) {
        ImageVector r0 = _groupRemove;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.GroupRemove", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.0f, 10.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.reflectiveCurveToRelative(-0.45f, 1.0f, -1.0f, 1.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.curveTo(18.45f, 11.0f, 18.0f, 10.55f, 18.0f, 10.0f);
        r12.close();
        r12.moveTo(8.0f, 4.0f);
        r12.curveTo(5.79f, 4.0f, 4.0f, 5.79f, 4.0f, 8.0f);
        r12.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
        r12.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
        r12.reflectiveCurveTo(10.21f, 4.0f, 8.0f, 4.0f);
        r12.close();
        r12.moveTo(8.0f, 13.0f);
        r12.curveToRelative(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(16.0f, 14.34f, 10.67f, 13.0f, 8.0f, 13.0f);
        r12.close();
        r12.moveTo(12.51f, 4.05f);
        r12.curveTo(13.43f, 5.11f, 14.0f, 6.49f, 14.0f, 8.0f);
        r12.reflectiveCurveToRelative(-0.57f, 2.89f, -1.49f, 3.95f);
        r12.curveTo(14.47f, 11.7f, 16.0f, 10.04f, 16.0f, 8.0f);
        r12.reflectiveCurveTo(14.47f, 4.3f, 12.51f, 4.05f);
        r12.close();
        r12.moveTo(16.53f, 13.83f);
        r12.curveTo(17.42f, 14.66f, 18.0f, 15.7f, 18.0f, 17.0f);
        r12.verticalLineToRelative(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveTo(20.0f, 15.55f, 18.41f, 14.49f, 16.53f, 13.83f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _groupRemove = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
