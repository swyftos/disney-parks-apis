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

/* JADX INFO: compiled from: NoFlash.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_noFlash", "Landroidx/compose/ui/graphics/vector/ImageVector;", "NoFlash", "Landroidx/compose/material/icons/Icons$Filled;", "getNoFlash", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NoFlashKt {
    private static ImageVector _noFlash;

    static {
    }

    public static final ImageVector getNoFlash(Icons.Filled r19) {
        ImageVector r0 = _noFlash;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.NoFlash", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r12 = new PathBuilder();
        r12.moveTo(13.93f, 13.93f);
        r12.lineTo(2.45f, 2.45f);
        r12.lineTo(1.04f, 3.87f);
        r12.lineToRelative(5.3f, 5.3f);
        r12.lineTo(6.14f, 9.4f);
        r12.horizontalLineTo(3.6f);
        r12.curveTo(2.72f, 9.4f, 2.0f, 10.12f, 2.0f, 11.0f);
        r12.verticalLineToRelative(9.4f);
        r12.curveTo(2.0f, 21.28f, 2.72f, 22.0f, 3.6f, 22.0f);
        r12.horizontalLineToRelative(12.8f);
        r12.curveToRelative(0.75f, 0.0f, 1.38f, -0.52f, 1.55f, -1.22f);
        r12.lineToRelative(2.18f, 2.18f);
        r12.lineToRelative(1.41f, -1.41f);
        r12.lineTo(18.0f, 18.0f);
        r12.lineTo(13.93f, 13.93f);
        r12.close();
        r12.moveTo(10.0f, 20.0f);
        r12.curveToRelative(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        r12.curveToRelative(0.0f, -1.95f, 1.4f, -3.57f, 3.25f, -3.92f);
        r12.lineToRelative(1.57f, 1.57f);
        r12.curveToRelative(-0.26f, -0.09f, -0.53f, -0.15f, -0.82f, -0.15f);
        r12.curveToRelative(-1.38f, 0.0f, -2.5f, 1.12f, -2.5f, 2.5f);
        r12.curveToRelative(0.0f, 1.38f, 1.12f, 2.5f, 2.5f, 2.5f);
        r12.curveToRelative(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        r12.curveToRelative(0.0f, -0.29f, -0.06f, -0.56f, -0.15f, -0.82f);
        r12.lineToRelative(1.57f, 1.57f);
        r12.curveTo(13.57f, 18.6f, 11.95f, 20.0f, 10.0f, 20.0f);
        r12.close();
        r12.moveTo(18.0f, 15.17f);
        r12.lineTo(10.83f, 8.0f);
        r12.horizontalLineToRelative(1.75f);
        r12.lineToRelative(1.28f, 1.4f);
        r12.horizontalLineToRelative(2.54f);
        r12.curveToRelative(0.88f, 0.0f, 1.6f, 0.72f, 1.6f, 1.6f);
        r12.verticalLineTo(15.17f);
        r12.close();
        r12.moveTo(20.4f, 5.6f);
        r12.horizontalLineTo(22.0f);
        r12.lineTo(19.0f, 11.0f);
        r12.verticalLineTo(7.0f);
        r12.horizontalLineToRelative(-1.0f);
        r12.verticalLineTo(2.0f);
        r12.horizontalLineToRelative(4.0f);
        r12.lineTo(20.4f, 5.6f);
        r12.close();
        ImageVector r2 = ImageVector.Builder.addPath-oIyEayM$default(r1, r12.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _noFlash = r2;
        Intrinsics.checkNotNull(r2);
        return r2;
    }
}
