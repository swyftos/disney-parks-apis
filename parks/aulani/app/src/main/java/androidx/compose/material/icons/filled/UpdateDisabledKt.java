package androidx.compose.material.icons.filled;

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

/* JADX INFO: compiled from: UpdateDisabled.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_updateDisabled", "Landroidx/compose/ui/graphics/vector/ImageVector;", "UpdateDisabled", "Landroidx/compose/material/icons/Icons$Filled;", "getUpdateDisabled", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class UpdateDisabledKt {
    private static ImageVector _updateDisabled;

    static {
    }

    public static final ImageVector getUpdateDisabled(Icons.Filled r19) {
        ImageVector r0 = _updateDisabled;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.UpdateDisabled", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(8.67f, 5.84f);
        r12.lineTo(7.22f, 4.39f);
        r12.curveTo(8.6f, 3.51f, 10.24f, 3.0f, 12.0f, 3.0f);
        r12.curveToRelative(2.74f, 0.0f, 5.19f, 1.23f, 6.84f, 3.16f);
        r12.lineTo(21.0f, 4.0f);
        r12.verticalLineToRelative(6.0f);
        r12.horizontalLineToRelative(-6.0f);
        r12.lineToRelative(2.41f, -2.41f);
        r12.curveTo(16.12f, 6.02f, 14.18f, 5.0f, 12.0f, 5.0f);
        r12.curveTo(10.8f, 5.0f, 9.66f, 5.31f, 8.67f, 5.84f);
        r12.close();
        r12.moveTo(13.0f, 7.0f);
        r12.horizontalLineToRelative(-2.0f);
        r12.verticalLineToRelative(1.17f);
        r12.lineToRelative(2.0f, 2.0f);
        r12.verticalLineTo(7.0f);
        r12.close();
        r12.moveTo(19.78f, 22.61f);
        r12.lineToRelative(-3.0f, -3.0f);
        r12.curveTo(15.39f, 20.48f, 13.76f, 21.0f, 12.0f, 21.0f);
        r12.curveToRelative(-4.97f, 0.0f, -9.0f, -4.03f, -9.0f, -9.0f);
        r12.curveToRelative(0.0f, -1.76f, 0.51f, -3.4f, 1.39f, -4.78f);
        r12.lineTo(1.39f, 4.22f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineToRelative(18.38f, 18.38f);
        r12.lineTo(19.78f, 22.61f);
        r12.close();
        r12.moveTo(15.32f, 18.15f);
        r12.lineTo(5.84f, 8.67f);
        r12.curveTo(5.31f, 9.66f, 5.0f, 10.8f, 5.0f, 12.0f);
        r12.curveToRelative(0.0f, 3.86f, 3.14f, 7.0f, 7.0f, 7.0f);
        r12.curveTo(13.2f, 19.0f, 14.34f, 18.69f, 15.32f, 18.15f);
        r12.close();
        r12.moveTo(20.94f, 13.0f);
        r12.horizontalLineToRelative(-2.02f);
        r12.curveToRelative(-0.12f, 0.83f, -0.39f, 1.61f, -0.77f, 2.32f);
        r12.lineToRelative(1.47f, 1.47f);
        r12.curveTo(20.32f, 15.67f, 20.79f, 14.38f, 20.94f, 13.0f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _updateDisabled = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
