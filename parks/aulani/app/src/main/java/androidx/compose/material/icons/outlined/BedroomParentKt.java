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

/* JADX INFO: compiled from: BedroomParent.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_bedroomParent", "Landroidx/compose/ui/graphics/vector/ImageVector;", "BedroomParent", "Landroidx/compose/material/icons/Icons$Outlined;", "getBedroomParent", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BedroomParentKt {
    private static ImageVector _bedroomParent;

    static {
    }

    public static final ImageVector getBedroomParent(Icons.Outlined r19) {
        ImageVector r0 = _bedroomParent;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.BedroomParent", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(18.35f, 11.45f);
        r12.verticalLineTo(9.0f);
        r12.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r12.horizontalLineTo(13.0f);
        r12.curveToRelative(-0.37f, 0.0f, -0.72f, 0.12f, -1.0f, 0.32f);
        r12.curveTo(11.72f, 7.12f, 11.37f, 7.0f, 11.0f, 7.0f);
        r12.horizontalLineTo(7.65f);
        r12.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r12.verticalLineToRelative(2.45f);
        r12.curveTo(5.25f, 11.91f, 5.0f, 12.51f, 5.0f, 13.17f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineToRelative(1.5f);
        r12.verticalLineToRelative(-1.5f);
        r12.horizontalLineToRelative(11.0f);
        r12.verticalLineTo(17.0f);
        r12.horizontalLineTo(19.0f);
        r12.verticalLineToRelative(-3.83f);
        r12.curveTo(19.0f, 12.51f, 18.75f, 11.91f, 18.35f, 11.45f);
        r12.close();
        r12.moveTo(16.75f, 10.5f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineTo(10.5f);
        r12.close();
        r12.moveTo(7.25f, 8.5f);
        r12.horizontalLineToRelative(4.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(-4.0f);
        r12.verticalLineTo(8.5f);
        r12.close();
        r12.moveTo(17.5f, 14.0f);
        r12.horizontalLineToRelative(-11.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.curveToRelative(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r12.horizontalLineToRelative(9.0f);
        r12.curveToRelative(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r12.verticalLineTo(14.0f);
        r12.close();
        r12.moveTo(20.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.horizontalLineTo(4.0f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineTo(20.0f);
        r12.moveTo(20.0f, 2.0f);
        r12.horizontalLineTo(4.0f);
        r12.curveTo(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        r12.verticalLineToRelative(16.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(16.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineTo(4.0f);
        r12.curveTo(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _bedroomParent = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
