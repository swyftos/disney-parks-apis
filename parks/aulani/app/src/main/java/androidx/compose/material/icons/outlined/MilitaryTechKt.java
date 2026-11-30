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

/* JADX INFO: compiled from: MilitaryTech.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_militaryTech", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MilitaryTech", "Landroidx/compose/material/icons/Icons$Outlined;", "getMilitaryTech", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MilitaryTechKt {
    private static ImageVector _militaryTech;

    static {
    }

    public static final ImageVector getMilitaryTech(Icons.Outlined r19) {
        ImageVector r0 = _militaryTech;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.MilitaryTech", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 10.43f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineTo(7.0f);
        r12.verticalLineToRelative(8.43f);
        r12.curveToRelative(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
        r12.lineToRelative(4.18f, 2.51f);
        r12.lineToRelative(-0.99f, 2.34f);
        r12.lineToRelative(-3.41f, 0.29f);
        r12.lineToRelative(2.59f, 2.24f);
        r12.lineTo(9.07f, 22.0f);
        r12.lineTo(12.0f, 20.23f);
        r12.lineTo(14.93f, 22.0f);
        r12.lineToRelative(-0.78f, -3.33f);
        r12.lineToRelative(2.59f, -2.24f);
        r12.lineToRelative(-3.41f, -0.29f);
        r12.lineToRelative(-0.99f, -2.34f);
        r12.lineToRelative(4.18f, -2.51f);
        r12.curveTo(16.82f, 11.11f, 17.0f, 10.79f, 17.0f, 10.43f);
        r12.close();
        r12.moveTo(11.0f, 11.07f);
        r12.lineToRelative(-2.0f, -1.2f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(11.07f);
        r12.close();
        r12.moveTo(15.0f, 9.87f);
        r12.lineToRelative(-2.0f, 1.2f);
        r12.verticalLineTo(4.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(9.87f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _militaryTech = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
