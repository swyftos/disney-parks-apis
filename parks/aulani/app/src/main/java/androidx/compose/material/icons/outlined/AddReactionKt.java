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

/* JADX INFO: compiled from: AddReaction.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_addReaction", "Landroidx/compose/ui/graphics/vector/ImageVector;", "AddReaction", "Landroidx/compose/material/icons/Icons$Outlined;", "getAddReaction", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AddReactionKt {
    private static ImageVector _addReaction;

    static {
    }

    public static final ImageVector getAddReaction(Icons.Outlined r19) {
        ImageVector r0 = _addReaction;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.AddReaction", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.0f, 9.5f);
        r12.curveTo(7.0f, 8.67f, 7.67f, 8.0f, 8.5f, 8.0f);
        r12.reflectiveCurveTo(10.0f, 8.67f, 10.0f, 9.5f);
        r12.curveToRelative(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        r12.reflectiveCurveTo(7.0f, 10.33f, 7.0f, 9.5f);
        r12.close();
        r12.moveTo(12.0f, 17.5f);
        r12.curveToRelative(2.33f, 0.0f, 4.31f, -1.46f, 5.11f, -3.5f);
        r12.horizontalLineTo(6.89f);
        r12.curveTo(7.69f, 16.04f, 9.67f, 17.5f, 12.0f, 17.5f);
        r12.close();
        r12.moveTo(15.5f, 11.0f);
        r12.curveToRelative(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        r12.curveTo(17.0f, 8.67f, 16.33f, 8.0f, 15.5f, 8.0f);
        r12.reflectiveCurveTo(14.0f, 8.67f, 14.0f, 9.5f);
        r12.curveTo(14.0f, 10.33f, 14.67f, 11.0f, 15.5f, 11.0f);
        r12.close();
        r12.moveTo(22.0f, 1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(5.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineTo(1.0f);
        r12.close();
        r12.moveTo(20.0f, 12.0f);
        r12.curveToRelative(0.0f, 4.42f, -3.58f, 8.0f, -8.0f, 8.0f);
        r12.reflectiveCurveToRelative(-8.0f, -3.58f, -8.0f, -8.0f);
        r12.curveToRelative(0.0f, -4.42f, 3.58f, -8.0f, 8.0f, -8.0f);
        r12.curveToRelative(1.46f, 0.0f, 2.82f, 0.4f, 4.0f, 1.08f);
        r12.verticalLineTo(2.84f);
        r12.curveTo(14.77f, 2.3f, 13.42f, 2.0f, 11.99f, 2.0f);
        r12.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r12.curveToRelative(0.0f, 5.52f, 4.47f, 10.0f, 9.99f, 10.0f);
        r12.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r12.curveToRelative(0.0f, -1.05f, -0.17f, -2.05f, -0.47f, -3.0f);
        r12.horizontalLineToRelative(-2.13f);
        r12.curveTo(19.78f, 9.93f, 20.0f, 10.94f, 20.0f, 12.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _addReaction = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
