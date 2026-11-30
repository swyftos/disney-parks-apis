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

/* JADX INFO: compiled from: HdrAuto.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0001*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"_hdrAuto", "Landroidx/compose/ui/graphics/vector/ImageVector;", "HdrAuto", "Landroidx/compose/material/icons/Icons$Filled;", "getHdrAuto", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "material-icons-extended_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class HdrAutoKt {
    private static ImageVector _hdrAuto;

    static {
    }

    public static final ImageVector getHdrAuto(Icons.Filled r20) {
        ImageVector r0 = _hdrAuto;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNull(r0);
        return r0;
    L6:
        ImageVector.Builder r1 = new ImageVector.Builder("Filled.HdrAuto", Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 24.0f, 24.0f, 0, 0, false, 96, null);
        int r3 = VectorKt.getDefaultFillType();
        Brush r5 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r10 = StrokeCap.Companion.getButt-KaPHkGw();
        int r11 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r2 = new PathBuilder();
        r2.moveTo(12.04f, 8.04f);
        r2.lineToRelative(-0.09f, 0.0f);
        r2.lineToRelative(-1.6f, 4.55f);
        r2.lineToRelative(3.29f, 0.0f);
        r2.close();
        ImageVector.Builder.addPath-oIyEayM$default(r1, r2.getNodes(), r3, "", r5, 1.0f, null, 1.0f, 1.0f, r10, r11, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int r4 = VectorKt.getDefaultFillType();
        Brush r6 = new SolidColor(Color.Companion.getBlack-0d7_KjU(), null);
        int r12 = StrokeCap.Companion.getButt-KaPHkGw();
        int r13 = StrokeJoin.Companion.getBevel-LxFBmk8();
        PathBuilder r14 = new PathBuilder();
        r14.moveTo(12.0f, 2.0f);
        r14.curveTo(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r14.reflectiveCurveToRelative(4.48f, 10.0f, 10.0f, 10.0f);
        r14.reflectiveCurveToRelative(10.0f, -4.48f, 10.0f, -10.0f);
        r14.reflectiveCurveTo(17.52f, 2.0f, 12.0f, 2.0f);
        r14.close();
        r14.moveTo(15.21f, 17.0f);
        r14.lineToRelative(-0.98f, -2.81f);
        r14.horizontalLineTo(9.78f);
        r14.lineToRelative(-1.0f, 2.81f);
        r14.horizontalLineToRelative(-1.9f);
        r14.lineToRelative(4.13f, -11.0f);
        r14.horizontalLineToRelative(1.97f);
        r14.lineToRelative(4.13f, 11.0f);
        r14.horizontalLineTo(15.21f);
        r14.close();
        ImageVector r7 = ImageVector.Builder.addPath-oIyEayM$default(r1, r14.getNodes(), r4, "", r6, 1.0f, null, 1.0f, 1.0f, r12, r13, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _hdrAuto = r7;
        Intrinsics.checkNotNull(r7);
        return r7;
    }
}
