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

/* JADX INFO: compiled from: MilitaryTech.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_militaryTech", "Landroidx/compose/ui/graphics/vector/ImageVector;", "MilitaryTech", "Landroidx/compose/material/icons/Icons$Rounded;", "getMilitaryTech", "(Landroidx/compose/material/icons/Icons$Rounded;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MilitaryTechKt {
    private static ImageVector _militaryTech;

    static {
    }

    public static final ImageVector getMilitaryTech(Icons.Rounded r19) {
        ImageVector r0 = _militaryTech;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Rounded.MilitaryTech", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(17.0f, 10.43f);
        r12.verticalLineTo(3.0f);
        r12.curveToRelative(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r12.horizontalLineTo(8.0f);
        r12.curveTo(7.45f, 2.0f, 7.0f, 2.45f, 7.0f, 3.0f);
        r12.verticalLineToRelative(7.43f);
        r12.curveToRelative(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
        r12.lineToRelative(4.18f, 2.51f);
        r12.lineToRelative(-0.99f, 2.34f);
        r12.lineToRelative(-2.22f, 0.19f);
        r12.curveTo(8.0f, 16.37f, 7.82f, 16.92f, 8.16f, 17.21f);
        r12.lineToRelative(1.69f, 1.46f);
        r12.lineToRelative(-0.51f, 2.18f);
        r12.curveToRelative(-0.1f, 0.43f, 0.37f, 0.77f, 0.75f, 0.54f);
        r12.lineTo(12.0f, 20.23f);
        r12.lineToRelative(1.91f, 1.15f);
        r12.curveToRelative(0.38f, 0.23f, 0.85f, -0.11f, 0.75f, -0.54f);
        r12.lineToRelative(-0.51f, -2.18f);
        r12.lineToRelative(1.69f, -1.46f);
        r12.curveToRelative(0.33f, -0.29f, 0.16f, -0.84f, -0.29f, -0.88f);
        r12.lineToRelative(-2.22f, -0.19f);
        r12.lineToRelative(-0.99f, -2.34f);
        r12.lineToRelative(4.18f, -2.51f);
        r12.curveTo(16.82f, 11.11f, 17.0f, 10.79f, 17.0f, 10.43f);
        r12.close();
        r12.moveTo(13.0f, 12.23f);
        r12.lineToRelative(-1.0f, 0.6f);
        r12.lineToRelative(-1.0f, -0.6f);
        r12.verticalLineTo(3.0f);
        r12.horizontalLineToRelative(2.0f);
        r12.verticalLineTo(12.23f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _militaryTech = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
