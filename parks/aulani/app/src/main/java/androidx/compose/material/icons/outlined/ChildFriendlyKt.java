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

/* JADX INFO: compiled from: ChildFriendly.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_childFriendly", "Landroidx/compose/ui/graphics/vector/ImageVector;", "ChildFriendly", "Landroidx/compose/material/icons/Icons$Outlined;", "getChildFriendly", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ChildFriendlyKt {
    private static ImageVector _childFriendly;

    static {
    }

    public static final ImageVector getChildFriendly(Icons.Outlined r19) {
        ImageVector r0 = _childFriendly;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.ChildFriendly", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 2.0f);
        r12.verticalLineToRelative(8.0f);
        r12.horizontalLineToRelative(8.0f);
        r12.curveToRelative(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
        r12.close();
        r12.moveTo(15.0f, 8.0f);
        r12.lineTo(15.0f, 4.34f);
        r12.curveToRelative(1.7f, 0.6f, 3.05f, 1.95f, 3.66f, 3.66f);
        r12.lineTo(15.0f, 8.0f);
        r12.close();
        r12.moveTo(6.44f, 11.0f);
        r12.lineToRelative(-0.95f, -2.0f);
        r12.lineTo(2.0f, 9.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.22f);
        r12.reflectiveCurveToRelative(1.89f, 4.07f, 2.12f, 4.42f);
        r12.curveToRelative(-1.1f, 0.59f, -1.84f, 1.75f, -1.84f, 3.08f);
        r12.curveTo(4.5f, 20.43f, 6.07f, 22.0f, 8.0f, 22.0f);
        r12.curveToRelative(1.76f, 0.0f, 3.22f, -1.3f, 3.46f, -3.0f);
        r12.horizontalLineToRelative(2.08f);
        r12.curveToRelative(0.24f, 1.7f, 1.7f, 3.0f, 3.46f, 3.0f);
        r12.curveToRelative(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        r12.curveToRelative(0.0f, -1.04f, -0.46f, -1.97f, -1.18f, -2.61f);
        r12.curveTo(20.37f, 14.54f, 21.0f, 12.84f, 21.0f, 11.0f);
        r12.lineTo(6.44f, 11.0f);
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
        r12.moveTo(17.74f, 14.66f);
        r12.lineToRelative(-0.29f, 0.37f);
        r12.curveToRelative(-0.14f, -0.02f, -0.3f, -0.03f, -0.45f, -0.03f);
        r12.curveToRelative(-1.39f, 0.0f, -2.6f, 0.82f, -3.16f, 2.0f);
        r12.horizontalLineToRelative(-2.68f);
        r12.curveToRelative(-0.5f, -1.04f, -1.5f, -1.8f, -2.68f, -1.97f);
        r12.lineToRelative(-0.44f, -0.67f);
        r12.curveToRelative(-0.1f, -0.17f, -0.34f, -0.69f, -0.67f, -1.36f);
        r12.horizontalLineToRelative(11.29f);
        r12.curveToRelative(-0.21f, 0.59f, -0.52f, 1.15f, -0.92f, 1.66f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _childFriendly = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
