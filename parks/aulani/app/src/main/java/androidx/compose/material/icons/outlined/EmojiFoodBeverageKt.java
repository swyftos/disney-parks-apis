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

/* JADX INFO: compiled from: EmojiFoodBeverage.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_emojiFoodBeverage", "Landroidx/compose/ui/graphics/vector/ImageVector;", "EmojiFoodBeverage", "Landroidx/compose/material/icons/Icons$Outlined;", "getEmojiFoodBeverage", "(Landroidx/compose/material/icons/Icons$Outlined;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EmojiFoodBeverageKt {
    private static ImageVector _emojiFoodBeverage;

    static {
    }

    public static final ImageVector getEmojiFoodBeverage(Icons.Outlined r19) {
        ImageVector r0 = _emojiFoodBeverage;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Outlined.EmojiFoodBeverage", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(2.0f, 19.0f);
        r2.horizontalLineToRelative(18.0f);
        r2.verticalLineToRelative(2.0f);
        r2.horizontalLineToRelative(-18.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(20.0f, 3.0f);
        r14.horizontalLineTo(4.0f);
        r14.verticalLineToRelative(10.0f);
        r14.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        r14.horizontalLineToRelative(6.0f);
        r14.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        r14.verticalLineToRelative(-3.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.curveToRelative(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        r14.verticalLineTo(5.0f);
        r14.curveTo(22.0f, 3.89f, 21.11f, 3.0f, 20.0f, 3.0f);
        r14.close();
        r14.moveTo(16.0f, 13.0f);
        r14.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        r14.horizontalLineTo(8.0f);
        r14.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        r14.verticalLineTo(5.0f);
        r14.horizontalLineToRelative(3.0f);
        r14.verticalLineToRelative(1.4f);
        r14.lineTo(7.19f, 7.85f);
        r14.curveTo(7.07f, 7.94f, 7.0f, 8.09f, 7.0f, 8.24f);
        r14.verticalLineToRelative(4.26f);
        r14.curveTo(7.0f, 12.78f, 7.22f, 13.0f, 7.5f, 13.0f);
        r14.horizontalLineToRelative(4.0f);
        r14.curveToRelative(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        r14.verticalLineTo(8.24f);
        r14.curveToRelative(0.0f, -0.15f, -0.07f, -0.3f, -0.19f, -0.39f);
        r14.lineTo(10.0f, 6.4f);
        r14.verticalLineTo(5.0f);
        r14.horizontalLineToRelative(6.0f);
        r14.verticalLineTo(13.0f);
        r14.close();
        r14.moveTo(9.5f, 7.28f);
        r14.lineToRelative(1.5f, 1.2f);
        r14.verticalLineTo(12.0f);
        r14.horizontalLineTo(8.0f);
        r14.verticalLineTo(8.48f);
        r14.lineTo(9.5f, 7.28f);
        r14.close();
        r14.moveTo(20.0f, 8.0f);
        r14.horizontalLineToRelative(-2.0f);
        r14.verticalLineTo(5.0f);
        r14.horizontalLineToRelative(2.0f);
        r14.verticalLineTo(8.0f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _emojiFoodBeverage = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
