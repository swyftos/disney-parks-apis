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

/* JADX INFO: compiled from: Snowmobile.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_snowmobile", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Snowmobile", "Landroidx/compose/material/icons/Icons$Rounded;", "getSnowmobile", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnowmobileKt {
    private static ImageVector _snowmobile;

    static {
    }

    public static final ImageVector getSnowmobile(Icons.Rounded r19) {
        ImageVector r0 = _snowmobile;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.Snowmobile", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(11.0f, 6.0f);
        r12.curveToRelative(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(1.25f);
        r12.lineToRelative(1.45f, 1.3f);
        r12.lineTo(11.0f, 11.0f);
        r12.lineToRelative(-9.12f, -0.96f);
        r12.curveTo(0.88f, 9.93f, 0.0f, 10.72f, 0.0f, 11.73f);
        r12.curveToRelative(0.0f, 0.75f, 0.49f, 1.41f, 1.21f, 1.63f);
        r12.lineToRelative(3.33f, 1.0f);
        r12.lineToRelative(-3.49f, 1.88f);
        r12.curveTo(-0.77f, 17.22f, -0.07f, 20.0f, 2.0f, 20.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.curveToRelative(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r12.reflectiveCurveToRelative(0.45f, 1.0f, 1.0f, 1.0f);
        r12.horizontalLineToRelative(5.0f);
        r12.curveToRelative(1.13f, 0.0f, 2.11f, -0.62f, 2.63f, -1.55f);
        r12.curveToRelative(0.36f, -0.65f, -0.15f, -1.45f, -0.9f, -1.45f);
        r12.curveToRelative(-0.34f, 0.0f, -0.68f, 0.16f, -0.84f, 0.47f);
        r12.curveTo(21.72f, 17.78f, 21.38f, 18.0f, 21.0f, 18.0f);
        r12.horizontalLineToRelative(-0.17f);
        r12.lineToRelative(-2.2f, -2.2f);
        r12.curveTo(20.58f, 15.37f, 22.0f, 14.4f, 22.0f, 13.0f);
        r12.curveToRelative(0.0f, -0.89f, -7.72f, -7.75f, -7.72f, -7.75f);
        r12.curveTo(14.1f, 5.09f, 13.87f, 5.0f, 13.62f, 5.0f);
        r12.horizontalLineTo(12.0f);
        r12.curveTo(11.45f, 5.0f, 11.0f, 5.45f, 11.0f, 6.0f);
        r12.close();
        r12.moveTo(8.0f, 18.0f);
        r12.horizontalLineTo(2.0f);
        r12.lineToRelative(5.25f, -2.83f);
        r12.lineTo(10.0f, 16.0f);
        r12.curveTo(10.0f, 17.1f, 9.11f, 18.0f, 8.0f, 18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _snowmobile = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
