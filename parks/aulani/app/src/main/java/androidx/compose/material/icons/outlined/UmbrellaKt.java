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

/* JADX INFO: compiled from: Umbrella.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_umbrella", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Umbrella", "Landroidx/compose/material/icons/Icons$Outlined;", "getUmbrella", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UmbrellaKt {
    private static ImageVector _umbrella;

    static {
    }

    public static final ImageVector getUmbrella(Icons.Outlined r19) {
        ImageVector r0 = _umbrella;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Umbrella", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(14.5f, 6.92f);
        r12.lineTo(13.0f, 5.77f);
        r12.verticalLineTo(3.88f);
        r12.verticalLineTo(3.4f);
        r12.curveToRelative(0.0f, -0.26f, 0.22f, -0.48f, 0.5f, -0.48f);
        r12.curveToRelative(0.28f, 0.0f, 0.5f, 0.21f, 0.5f, 0.48f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(3.4f);
        r12.curveTo(16.0f, 2.07f, 14.88f, 1.0f, 13.5f, 1.0f);
        r12.curveTo(12.12f, 1.0f, 11.0f, 2.07f, 11.0f, 3.4f);
        r12.verticalLineToRelative(0.48f);
        r12.verticalLineToRelative(1.89f);
        r12.lineTo(9.5f, 6.92f);
        r12.lineTo(6.0f, 6.07f);
        r12.lineToRelative(5.05f, 15.25f);
        r12.curveTo(11.2f, 21.77f, 11.6f, 22.0f, 12.0f, 22.0f);
        r12.reflectiveCurveToRelative(0.8f, -0.23f, 0.95f, -0.69f);
        r12.lineTo(18.0f, 6.07f);
        r12.lineTo(14.5f, 6.92f);
        r12.close();
        r12.moveTo(13.28f, 8.5f);
        r12.lineToRelative(0.76f, 0.58f);
        r12.lineToRelative(0.92f, -0.23f);
        r12.lineTo(13.0f, 14.8f);
        r12.verticalLineTo(8.29f);
        r12.lineTo(13.28f, 8.5f);
        r12.close();
        r12.moveTo(9.96f, 9.09f);
        r12.lineToRelative(0.76f, -0.58f);
        r12.lineTo(11.0f, 8.29f);
        r12.verticalLineToRelative(6.51f);
        r12.lineTo(9.03f, 8.86f);
        r12.lineTo(9.96f, 9.09f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _umbrella = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
