package androidx.compose.material.icons.sharp;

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

/* JADX INFO: compiled from: DesignServices.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_designServices", "Landroidx/compose/ui/graphics/vector/ImageVector;", "DesignServices", "Landroidx/compose/material/icons/Icons$Sharp;", "getDesignServices", "(Landroidx/compose/material/icons/Icons$Sharp;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DesignServicesKt {
    private static ImageVector _designServices;

    static {
    }

    public static final ImageVector getDesignServices(Icons.Sharp r19) {
        ImageVector r0 = _designServices;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Sharp.DesignServices", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(21.79f, 17.06f);
        r2.lineToRelative(-5.55f, -5.55f);
        r2.lineToRelative(1.57f, -1.57f);
        r2.lineToRelative(-3.75f, -3.75f);
        r2.lineToRelative(-1.57f, 1.57f);
        r2.lineTo(6.94f, 2.21f);
        r2.lineTo(2.21f, 6.94f);
        r2.lineToRelative(5.55f, 5.55f);
        r2.lineTo(3.0f, 17.25f);
        r2.verticalLineTo(21.0f);
        r2.horizontalLineToRelative(3.75f);
        r2.lineToRelative(4.76f, -4.76f);
        r2.lineToRelative(5.55f, 5.55f);
        r2.lineToRelative(0.0f, 0.0f);
        r2.verticalLineToRelative(0.0f);
        r2.lineTo(21.79f, 17.06f);
        r2.close();
        r2.moveTo(9.18f, 11.07f);
        r2.lineTo(5.04f, 6.94f);
        r2.lineToRelative(1.9f, -1.9f);
        r2.lineToRelative(1.27f, 1.27f);
        r2.lineTo(7.02f, 7.5f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(1.19f, -1.19f);
        r2.lineToRelative(1.45f, 1.45f);
        r2.lineTo(9.18f, 11.07f);
        r2.close();
        r2.moveTo(12.93f, 14.82f);
        r2.lineToRelative(1.9f, -1.9f);
        r2.lineToRelative(1.45f, 1.45f);
        r2.lineToRelative(-1.19f, 1.19f);
        r2.lineToRelative(1.41f, 1.41f);
        r2.lineToRelative(1.19f, -1.19f);
        r2.lineToRelative(1.27f, 1.27f);
        r2.lineToRelative(-1.9f, 1.9f);
        r2.lineTo(12.93f, 14.82f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r7 = new PathBuilder();
        r7.moveTo(15.133f, 5.123f);
        r7.lineToRelative(2.538f, -2.538f);
        r7.lineToRelative(3.748f, 3.748f);
        r7.lineToRelative(-2.538f, 2.538f);
        r7.close();
        ImageVector r8 = ImageVector.Builder.addPath-oIyEayM$default(r1, r7.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _designServices = r8;
        Intrinsics.checkNotNull(r8);
        return r8;
    }
}
