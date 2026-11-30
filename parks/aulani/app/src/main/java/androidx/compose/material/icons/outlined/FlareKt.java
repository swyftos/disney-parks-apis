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

/* JADX INFO: compiled from: Flare.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_flare", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Flare", "Landroidx/compose/material/icons/Icons$Outlined;", "getFlare", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlareKt {
    private static ImageVector _flare;

    static {
    }

    public static final ImageVector getFlare(Icons.Outlined r21) {
        ImageVector r0 = _flare;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Flare", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(7.0f, 11.0f);
        r12.lineTo(1.0f, 11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.close();
        r12.moveTo(9.17f, 7.76f);
        r12.lineTo(7.05f, 5.64f);
        r12.lineTo(5.64f, 7.05f);
        r12.lineToRelative(2.12f, 2.12f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.close();
        r12.moveTo(13.0f, 1.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineTo(13.0f, 1.0f);
        r12.close();
        r12.moveTo(18.36f, 7.05f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(-2.12f, 2.12f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(2.12f, -2.12f);
        r12.close();
        r12.moveTo(17.0f, 11.0f);
        r12.verticalLineToRelative(2.0f);
        r12.horizontalLineToRelative(6.0f);
        r12.verticalLineToRelative(-2.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.close();
        r12.moveTo(12.0f, 9.0f);
        r12.curveToRelative(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r12.reflectiveCurveToRelative(1.34f, 3.0f, 3.0f, 3.0f);
        r12.reflectiveCurveToRelative(3.0f, -1.34f, 3.0f, -3.0f);
        r12.reflectiveCurveToRelative(-1.34f, -3.0f, -3.0f, -3.0f);
        r12.close();
        r12.moveTo(14.83f, 16.24f);
        r12.lineToRelative(2.12f, 2.12f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(-2.12f, -2.12f);
        r12.lineToRelative(-1.41f, 1.41f);
        r12.close();
        r12.moveTo(5.64f, 16.95f);
        r12.lineToRelative(1.41f, 1.41f);
        r12.lineToRelative(2.12f, -2.12f);
        r12.lineToRelative(-1.41f, -1.41f);
        r12.lineToRelative(-2.12f, 2.12f);
        r12.close();
        r12.moveTo(11.0f, 23.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-6.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(6.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _flare = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
