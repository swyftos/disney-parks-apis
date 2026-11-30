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

/* JADX INFO: compiled from: ChildFriendly.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_childFriendly", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ChildFriendly", "Landroidx/compose/material/icons/Icons$Rounded;", "getChildFriendly", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ChildFriendlyKt {
    private static ImageVector _childFriendly;

    static {
    }

    public static final ImageVector getChildFriendly(Icons.Rounded r19) {
        ImageVector r0 = _childFriendly;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.ChildFriendly", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 3.08f);
        r12.lineTo(13.0f, 10.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, -4.03f, -2.98f, -7.37f, -6.86f, -7.92f);
        r12.curveToRelative(-0.6f, -0.09f, -1.14f, 0.39f, -1.14f, 1.0f);
        r12.close();
        r12.moveTo(19.32f, 15.89f);
        r12.curveTo(20.37f, 14.54f, 21.0f, 12.84f, 21.0f, 11.0f);
        r12.lineTo(6.44f, 11.0f);
        r12.lineToRelative(-0.68f, -1.43f);
        r12.curveTo(5.6f, 9.22f, 5.24f, 9.0f, 4.86f, 9.0f);
        r12.lineTo(3.0f, 9.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.22f);
        r12.reflectiveCurveToRelative(1.89f, 4.07f, 2.12f, 4.42f);
        r12.curveToRelative(-1.33f, 0.71f, -2.14f, 2.27f, -1.74f, 3.94f);
        r12.curveToRelative(0.3f, 1.26f, 1.34f, 2.27f, 2.6f, 2.55f);
        r12.curveToRelative(2.1f, 0.46f, 3.98f, -0.96f, 4.25f, -2.91f);
        r12.horizontalLineToRelative(2.08f);
        r12.curveToRelative(0.27f, 1.94f, 2.14f, 3.36f, 4.22f, 2.92f);
        r12.curveToRelative(1.27f, -0.27f, 2.31f, -1.27f, 2.63f, -2.53f);
        r12.curveToRelative(0.35f, -1.39f, -0.14f, -2.68f, -1.06f, -3.5f);
        r12.close();
        r12.moveTo(8.0f, 20.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveTo(7.17f, 17.0f, 8.0f, 17.0f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(8.83f, 20.0f, 8.0f, 20.0f);
        r12.close();
        r12.moveTo(17.0f, 20.0f);
        r12.curveToRelative(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        r12.reflectiveCurveTo(16.17f, 17.0f, 17.0f, 17.0f);
        r12.reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f);
        r12.reflectiveCurveTo(17.83f, 20.0f, 17.0f, 20.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _childFriendly = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
