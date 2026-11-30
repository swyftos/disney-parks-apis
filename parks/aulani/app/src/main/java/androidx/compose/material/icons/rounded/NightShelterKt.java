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

/* JADX INFO: compiled from: NightShelter.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_nightShelter", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NightShelter", "Landroidx/compose/material/icons/Icons$Rounded;", "getNightShelter", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NightShelterKt {
    private static ImageVector _nightShelter;

    static {
    }

    public static final ImageVector getNightShelter(Icons.Rounded r19) {
        ImageVector r0 = _nightShelter;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.NightShelter", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(10.8f, 3.9f);
        r12.lineToRelative(-6.0f, 4.5f);
        r12.curveTo(4.3f, 8.78f, 4.0f, 9.37f, 4.0f, 10.0f);
        r12.verticalLineToRelative(9.0f);
        r12.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r12.horizontalLineToRelative(12.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r12.verticalLineToRelative(-9.0f);
        r12.curveToRelative(0.0f, -0.63f, -0.3f, -1.22f, -0.8f, -1.6f);
        r12.lineToRelative(-6.0f, -4.5f);
        r12.curveTo(12.49f, 3.37f, 11.51f, 3.37f, 10.8f, 3.9f);
        r12.close();
        r12.moveTo(9.75f, 12.5f);
        r12.curveToRelative(0.69f, 0.0f, 1.25f, 0.56f, 1.25f, 1.25f);
        r12.reflectiveCurveTo(10.44f, 15.0f, 9.75f, 15.0f);
        r12.reflectiveCurveTo(8.5f, 14.44f, 8.5f, 13.75f);
        r12.reflectiveCurveTo(9.06f, 12.5f, 9.75f, 12.5f);
        r12.close();
        r12.moveTo(16.5f, 18.0f);
        r12.lineTo(16.5f, 18.0f);
        r12.curveToRelative(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        r12.verticalLineToRelative(-1.0f);
        r12.horizontalLineTo(8.0f);
        r12.verticalLineToRelative(1.0f);
        r12.curveTo(8.0f, 17.78f, 7.78f, 18.0f, 7.5f, 18.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(7.22f, 18.0f, 7.0f, 17.78f, 7.0f, 17.5f);
        r12.verticalLineToRelative(-6.0f);
        r12.curveTo(7.0f, 11.22f, 7.22f, 11.0f, 7.5f, 11.0f);
        r12.horizontalLineToRelative(0.0f);
        r12.curveTo(7.78f, 11.0f, 8.0f, 11.22f, 8.0f, 11.5f);
        r12.verticalLineToRelative(4.0f);
        r12.horizontalLineToRelative(3.5f);
        r12.verticalLineToRelative(-3.0f);
        r12.curveToRelative(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        r12.horizontalLineToRelative(3.0f);
        r12.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        r12.verticalLineToRelative(3.5f);
        r12.curveTo(17.0f, 17.78f, 16.78f, 18.0f, 16.5f, 18.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _nightShelter = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
