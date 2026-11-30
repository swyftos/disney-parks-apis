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

/* JADX INFO: compiled from: Tram.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_tram", "Landroidx/compose/ui/graphics/vector/ImageVector;", "Tram", "Landroidx/compose/material/icons/Icons$Outlined;", "getTram", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TramKt {
    private static ImageVector _tram;

    static {
    }

    public static final ImageVector getTram(Icons.Outlined r19) {
        ImageVector r0 = _tram;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.Tram", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.0f, 5.0f);
        r12.lineToRelative(0.75f, -1.5f);
        r12.lineTo(17.0f, 3.5f);
        r12.lineTo(17.0f, 2.0f);
        r12.lineTo(7.0f, 2.0f);
        r12.verticalLineToRelative(1.5f);
        r12.horizontalLineToRelative(4.75f);
        r12.lineTo(11.0f, 5.0f);
        r12.curveToRelative(-3.13f, 0.09f, -6.0f, 0.73f, -6.0f, 3.5f);
        r12.lineTo(5.0f, 17.0f);
        r12.curveToRelative(0.0f, 1.5f, 1.11f, 2.73f, 2.55f, 2.95f);
        r12.lineTo(6.0f, 21.5f);
        r12.verticalLineToRelative(0.5f);
        r12.horizontalLineToRelative(2.0f);
        r12.lineToRelative(2.0f, -2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineToRelative(-0.5f);
        r12.lineToRelative(-1.55f, -1.55f);
        r12.horizontalLineToRelative(-0.01f);
        r12.horizontalLineToRelative(0.01f);
        r12.curveTo(17.89f, 19.73f, 19.0f, 18.5f, 19.0f, 17.0f);
        r12.lineTo(19.0f, 8.5f);
        r12.curveToRelative(0.0f, -2.77f, -2.87f, -3.41f, -6.0f, -3.5f);
        r12.close();
        r12.moveTo(11.03f, 7.0f);
        r12.horizontalLineToRelative(1.94f);
        r12.curveToRelative(2.75f, 0.08f, 3.62f, 0.58f, 3.9f, 1.0f);
        r12.lineTo(7.13f, 8.0f);
        r12.curveToRelative(0.28f, -0.42f, 1.15f, -0.92f, 3.9f, -1.0f);
        r12.close();
        r12.moveTo(10.85f, 17.95f);
        r12.lineTo(7.74f, 17.95f);
        r12.curveTo(7.3f, 17.84f, 7.0f, 17.45f, 7.0f, 17.0f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineToRelative(3.89f);
        r12.curveToRelative(-0.24f, 0.27f, -0.39f, 0.61f, -0.39f, 1.0f);
        r12.curveToRelative(0.0f, 0.36f, 0.13f, 0.69f, 0.35f, 0.95f);
        r12.close();
        r12.moveTo(17.0f, 17.0f);
        r12.curveToRelative(0.0f, 0.45f, -0.3f, 0.84f, -0.74f, 0.95f);
        r12.horizontalLineToRelative(-3.11f);
        r12.curveToRelative(0.22f, -0.26f, 0.35f, -0.59f, 0.35f, -0.95f);
        r12.curveToRelative(0.0f, -0.39f, -0.15f, -0.73f, -0.39f, -1.0f);
        r12.lineTo(17.0f, 16.0f);
        r12.verticalLineToRelative(1.0f);
        r12.close();
        r12.moveTo(17.0f, 14.0f);
        r12.lineTo(7.0f, 14.0f);
        r12.verticalLineToRelative(-4.0f);
        r12.horizontalLineToRelative(10.0f);
        r12.verticalLineToRelative(4.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _tram = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
